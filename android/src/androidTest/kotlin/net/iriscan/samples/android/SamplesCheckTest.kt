package net.iriscan.samples.android

import android.content.res.AssetManager
import android.graphics.BitmapFactory
import android.util.Log
import androidx.test.platform.app.InstrumentationRegistry
import net.iriscan.sdk.BiometricSdkOperations
import org.json.JSONObject
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.Locale

/** ci/run.sh takes the results table from the log lines with this tag. */
private const val TAG = "SamplesCheck"

/**
 * The samples check on the device, iris and face: encodes every iris and face image of
 * samples/manifest.json, compares every pair of the same modality and checks that two images of
 * the same person match and images of different people do not. Face also runs the photo liveness
 * model on every face photo and checks that it returns a score from 0 to 1 (the photos are of live
 * people, but the check is that the model runs, not how it judges them). The build copies the
 * manifest and the images into the assets of this test (see build.gradle.kts).
 *
 * Face runs TensorFlow Lite (LiteRT) models through native libraries, so on the 16 KB page
 * emulator this is the check that those libraries load and work there.
 *
 * Logs the results table under [TAG] and fails when an image is not encoded, a comparison is not
 * as expected or a liveness score is not from 0 to 1.
 */
class SamplesCheckTest {

    /** An image of the manifest: who it shows and where it is in the test assets. */
    private class Sample(val id: String, val modality: String, val person: String, val path: String)

    @Test
    fun check() {
        val instrumentation = InstrumentationRegistry.getInstrumentation()
        // the images are in the test APK, the SDK runs in the app under test
        val assets = instrumentation.context.assets
        val sdk = setUpSdk(instrumentation.targetContext)
        val samples = readSamples(assets)
        val failures = ArrayList<String>()
        val rows = ArrayList<String>()
        // Face distances of every pair, in the results so that runtimes can be compared pair by pair
        val faceDistances = ArrayList<String>()

        for (modality in listOf("iris", "face")) {
            val ofModality = samples.filter { it.modality == modality }
            if (ofModality.isEmpty()) continue
            // Encode; a failure on one image is a result of the check, not the end of it
            val templates = ofModality.map { sample ->
                try {
                    val template = encode(sdk, assets, sample)
                    if (template == null) failures += "${sample.id}: not encoded, no $modality found"
                    template
                } catch (e: Throwable) {
                    failures += "${sample.id}: not encoded, $e"
                    null
                }
            }
            // Compare every pair of encoded images; an image that was not encoded is already a failure
            var compared = 0
            var asExpected = 0
            for (i in ofModality.indices) for (j in i + 1 until ofModality.size) {
                val a = templates[i] ?: continue
                val b = templates[j] ?: continue
                val samePerson = ofModality[i].person == ofModality[j].person
                val (score, matches) = compare(sdk, modality, a, b)
                val line = String.format(
                    Locale.ROOT, "%s / %s: score %.3f, %s, %s",
                    ofModality[i].id, ofModality[j].id, score,
                    if (matches) "match" else "no match", if (samePerson) "same person" else "different people",
                )
                println(line) // in logcat under the tag System.out
                if (modality == "face") faceDistances += String.format(Locale.ROOT, "%s / %s %.4f", ofModality[i].id, ofModality[j].id, score)
                compared++
                if (matches == samePerson) asExpected++ else failures += line
            }
            rows += "| $modality | ${templates.count { it != null }} / ${ofModality.size} | $asExpected / $compared |"
        }

        // Photo liveness on every face photo: the model must load and give a score from 0 to 1
        val faces = samples.filter { it.modality == "face" }
        if (faces.isNotEmpty()) {
            var scored = 0
            for (sample in faces) {
                try {
                    val score = sdk.face().livenessPhoto().score(decode(assets, sample))
                    println(String.format(Locale.ROOT, "%s: liveness score %.3f", sample.id, score))
                    if (score.isFinite() && score in 0.0..1.0) scored++
                    else failures += "${sample.id}: liveness score $score, not from 0 to 1"
                } catch (e: Throwable) {
                    failures += "${sample.id}: no liveness score, $e"
                }
            }
            rows += "| face liveness (photo) | $scored / ${faces.size} scored | - |"
        }

        // The table every platform writes (README, "Platform contract"), one log message per line.
        // Logcat drops empty messages, so the blank line is a single space.
        val table = listOf(
            "### android",
            "| modality | encoded | comparisons as expected |",
            "|---|---|---|",
        ) + rows + listOf(
            " ",
            if (failures.isEmpty()) "Failures: none" else "Failures:",
        ) + failures.map { "- $it" } + (
            if (faceDistances.isEmpty()) emptyList()
            else listOf(" ", "Face distances:") + faceDistances.map { "- $it" }
        )
        table.forEach { Log.i(TAG, it) }
        assertTrue(failures.joinToString("\n"), failures.isEmpty())
    }

    /**
     * BitmapFactory decodes the photo. Iris goes through convert() into the SDK's Image; face takes
     * the Bitmap itself, the platform image type. The template is null when the SDK finds nothing.
     */
    private fun encode(sdk: BiometricSdkOperations, assets: AssetManager, sample: Sample): ByteArray? {
        val photo = decode(assets, sample)
        return when (sample.modality) {
            "iris" -> sdk.iris().encoder().extractAndEncode(sdk.io().convert(photo))
            "face" -> sdk.face().encoder().extractAndEncode(photo)
            else -> error("unknown modality ${sample.modality}")
        }
    }

    /** The similarity or distance, and whether the two templates match by the SDK's threshold. */
    private fun compare(sdk: BiometricSdkOperations, modality: String, a: ByteArray, b: ByteArray): Pair<Double, Boolean> =
        when (modality) {
            // score() is the similarity from 0 to 1; matches() compares it with the threshold
            "iris" -> sdk.iris().matcher().let { it.score(a, b) to it.matches(a, b) }
            // matchScore() is the distance from 0 to 2; matches() compares it with the threshold
            else -> sdk.face().matcher().let { it.matchScore(a, b) to it.matches(a, b) }
        }

    private fun decode(assets: AssetManager, sample: Sample) =
        assets.open(sample.path).use { BitmapFactory.decodeStream(it) }
            ?: error("BitmapFactory cannot decode ${sample.path}")

    /** The iris and face images of samples/manifest.json; fingerprints are not in the check yet. */
    private fun readSamples(assets: AssetManager): List<Sample> {
        val manifest = assets.open("samples/manifest.json").bufferedReader().use { it.readText() }
        val entries = JSONObject(manifest).getJSONArray("samples")
        // scripts/fetch-samples.sh saves every image as samples/data/<id>.<extension of the original>
        val files = assets.list("samples/data").orEmpty()
        return (0 until entries.length()).map { entries.getJSONObject(it) }
            .filter { it.getString("modality") in setOf("iris", "face") }
            .map { entry ->
                val id = entry.getString("id")
                val file = files.firstOrNull { it.startsWith("$id.") }
                    ?: error("$id is not in samples/data: run scripts/fetch-samples.sh and build again")
                Sample(id, entry.getString("modality"), entry.getString("person"), "samples/data/$file")
            }
    }
}
