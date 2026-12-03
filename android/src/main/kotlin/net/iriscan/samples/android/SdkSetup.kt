package net.iriscan.samples.android

import android.content.Context
import net.iriscan.sdk.BiometricSdkFactory
import net.iriscan.sdk.BiometricSdkOperations
import net.iriscan.sdk.face.FaceEncodeProperties
import net.iriscan.sdk.face.FaceExtractProperties
import net.iriscan.sdk.face.FaceLivenessDetectionProperties
import net.iriscan.sdk.face.FaceMatchProperties
import net.iriscan.sdk.face.FaceNetModelConfiguration
import net.iriscan.sdk.face.LivenessModelPhotoConfiguration
import net.iriscan.sdk.iris.IrisEncodeProperties
import net.iriscan.sdk.iris.IrisExtractProperties
import net.iriscan.sdk.iris.IrisMatchProperties

/** FaceNet model of the example apps, as in the JVM sample: 160x160 input, 128-number embedding. */
private const val FACENET_MODEL_URL =
    "https://github.com/biometric-technologies/biometric-sdk-android-example/blob/master/app/src/main/assets/facenet.tflite?raw=true"
private const val FACENET_INPUT_SIZE = 160
private const val FACENET_EMBEDDING_LENGTH = 128

/** Distance threshold for FaceNet embeddings; the same value the README and the JVM sample use. */
private const val FACE_MATCH_THRESHOLD = 1.0

/** The photo liveness model the SDK README points to (DeePixBiS, 224x224 input). */
private const val LIVENESS_MODEL_URL =
    "https://github.com/biometric-technologies/liveness-detection-model/releases/download/v0.2.0/deePix.tflite"
private const val LIVENESS_INPUT_SIZE = 224
private const val LIVENESS_THRESHOLD = 0.5

/**
 * Sets up the SDK for iris and face and returns it; the app and the instrumented test both start
 * here. The SDK keeps the first setup of the process, so calling this again costs nothing.
 * The face models are downloaded on first use and cached by the SDK.
 */
fun setUpSdk(context: Context): BiometricSdkOperations {
    BiometricSdkFactory.initialize(
        BiometricSdkFactory.configBuilder()
            // On Android the SDK reads its files (models, cache) through a Context. It keeps it for
            // the life of the process, so it gets the application context, not an activity.
            .withContext(context.applicationContext)
            // the SDK's default iris settings; the match threshold is in IrisMatchProperties
            .withIris(IrisExtractProperties(), IrisEncodeProperties(), IrisMatchProperties())
            .withFace(
                extractor = FaceExtractProperties(),
                encoder = FaceEncodeProperties(
                    FaceNetModelConfiguration(
                        path = FACENET_MODEL_URL,
                        inputWidth = FACENET_INPUT_SIZE, inputHeight = FACENET_INPUT_SIZE,
                        outputLength = FACENET_EMBEDDING_LENGTH,
                        modelChecksum = null, modelChecksumMethod = null, overrideCacheOnWrongChecksum = null,
                    )
                ),
                matcher = FaceMatchProperties(threshold = FACE_MATCH_THRESHOLD),
                liveness = FaceLivenessDetectionProperties(
                    photo = LivenessModelPhotoConfiguration(
                        path = LIVENESS_MODEL_URL,
                        inputWidth = LIVENESS_INPUT_SIZE, inputHeight = LIVENESS_INPUT_SIZE,
                        threshold = LIVENESS_THRESHOLD,
                        modelChecksum = null, modelChecksumMethod = null, overrideCacheOnWrongChecksum = null,
                    ),
                    position = null,
                ),
            )
            .build()
    )
    return BiometricSdkFactory.getInstance() ?: error("The SDK did not initialize")
}
