# Samples for auto/models-android-16kb-pages

Commit 7ffbd013f48fea6487ee2e42af76021a8256aa54 of biometric-sdk-samples, biometric-sdk auto/models-android-16kb-pages, run https://github.com/biometric-technologies/biometric-sdk-samples/actions/runs/47140998306
Jobs: jvm success, java/web/c success, android success, ios skipped

### android: no results

```
> Task :sdk:compileDebugKotlinAndroid FAILED
e: Incompatible classes were found in dependencies. Remove them from the classpath or use '-Xskip-metadata-version-check' to suppress errors
e: file:///home/runner/.gradle/caches/8.14.3/transforms/3bf4852e66237c5689fe2a61d143774f/transformed/litert-api-2.3.2-api.jar!/META-INF/third_party.odml.litert.litert.kotlin_litert_api_for_maven.kotlin_module Module was compiled with an incompatible version of Kotlin. The binary version of its metadata is 2.4.0, expected version is 2.2.0.
e: file:///home/runner/work/biometric-sdk-samples/biometric-sdk-samples/sdk/src/androidMain/kotlin/net/iriscan/sdk/tf/InterpreterImpl.kt:66:34 Class 'com.google.ai.edge.litert.CompiledModel' was compiled with an incompatible version of Kotlin. The actual metadata version is 2.4.0, but the compiler version 2.2.0 can read versions up to 2.3.0.
e: file:///home/runner/work/biometric-sdk-samples/biometric-sdk-samples/sdk/src/androidMain/kotlin/net/iriscan/sdk/tf/InterpreterImpl.kt:66:53 Class 'com.google.ai.edge.litert.CompiledModel' was compiled with an incompatible version of Kotlin. The actual metadata version is 2.4.0, but the compiler version 2.2.0 can read versions up to 2.3.0.
e: file:///home/runner/work/biometric-sdk-samples/biometric-sdk-samples/sdk/src/androidMain/kotlin/net/iriscan/sdk/tf/InterpreterImpl.kt:67:30 Class 'com.google.ai.edge.litert.TensorBuffer' was compiled with an incompatible version of Kotlin. The actual metadata version is 2.4.0, but the compiler version 2.2.0 can read versions up to 2.3.0.
e: file:///home/runner/work/biometric-sdk-samples/biometric-sdk-samples/sdk/src/androidMain/kotlin/net/iriscan/sdk/tf/InterpreterImpl.kt:67:46 Class 'com.google.ai.edge.litert.CompiledModel' was compiled with an incompatible version of Kotlin. The actual metadata version is 2.4.0, but the compiler version 2.2.0 can read versions up to 2.3.0.
e: file:///home/runner/work/biometric-sdk-samples/biometric-sdk-samples/sdk/src/androidMain/kotlin/net/iriscan/sdk/tf/InterpreterImpl.kt:67:46 Class 'com.google.ai.edge.litert.CompiledModel' was compiled with an incompatible version of Kotlin. The actual metadata version is 2.4.0, but the compiler version 2.2.0 can read versions up to 2.3.0.
e: file:///home/runner/work/biometric-sdk-samples/biometric-sdk-samples/sdk/src/androidMain/kotlin/net/iriscan/sdk/tf/InterpreterImpl.kt:68:31 Class 'com.google.ai.edge.litert.TensorBuffer' was compiled with an incompatible version of Kotlin. The actual metadata version is 2.4.0, but the compiler version 2.2.0 can read versions up to 2.3.0.
e: file:///home/runner/work/biometric-sdk-samples/biometric-sdk-samples/sdk/src/androidMain/kotlin/net/iriscan/sdk/tf/InterpreterImpl.kt:68:47 Class 'com.google.ai.edge.litert.CompiledModel' was compiled with an incompatible version of Kotlin. The actual metadata version is 2.4.0, but the compiler version 2.2.0 can read versions up to 2.3.0.
e: file:///home/runner/work/biometric-sdk-samples/biometric-sdk-samples/sdk/src/androidMain/kotlin/net/iriscan/sdk/tf/InterpreterImpl.kt:68:47 Class 'com.google.ai.edge.litert.CompiledModel' was compiled with an incompatible version of Kotlin. The actual metadata version is 2.4.0, but the compiler version 2.2.0 can read versions up to 2.3.0.
e: file:///home/runner/work/biometric-sdk-samples/biometric-sdk-samples/sdk/src/androidMain/kotlin/net/iriscan/sdk/tf/InterpreterImpl.kt:70:58 Class 'com.google.ai.edge.litert.TensorBuffer' was compiled with an incompatible version of Kotlin. The actual metadata version is 2.4.0, but the compiler version 2.2.0 can read versions up to 2.3.0.
e: file:///home/runner/work/biometric-sdk-samples/biometric-sdk-samples/sdk/src/androidMain/kotlin/net/iriscan/sdk/tf/InterpreterImpl.kt:70:58 Class 'com.google.ai.edge.litert.TensorBuffer' was compiled with an incompatible version of Kotlin. The actual metadata version is 2.4.0, but the compiler version 2.2.0 can read versions up to 2.3.0.
e: file:///home/runner/work/biometric-sdk-samples/biometric-sdk-samples/sdk/src/androidMain/kotlin/net/iriscan/sdk/tf/InterpreterImpl.kt:71:26 Class 'com.google.ai.edge.litert.CompiledModel' was compiled with an incompatible version of Kotlin. The actual metadata version is 2.4.0, but the compiler version 2.2.0 can read versions up to 2.3.0.
e: file:///home/runner/work/biometric-sdk-samples/biometric-sdk-samples/sdk/src/androidMain/kotlin/net/iriscan/sdk/tf/InterpreterImpl.kt:71:26 Class 'com.google.ai.edge.litert.CompiledModel' was compiled with an incompatible version of Kotlin. The actual metadata version is 2.4.0, but the compiler version 2.2.0 can read versions up to 2.3.0.
e: file:///home/runner/work/biometric-sdk-samples/biometric-sdk-samples/sdk/src/androidMain/kotlin/net/iriscan/sdk/tf/InterpreterImpl.kt:72:49 Class 'com.google.ai.edge.litert.TensorBuffer' was compiled with an incompatible version of Kotlin. The actual metadata version is 2.4.0, but the compiler version 2.2.0 can read versions up to 2.3.0.
e: file:///home/runner/work/biometric-sdk-samples/biometric-sdk-samples/sdk/src/androidMain/kotlin/net/iriscan/sdk/tf/InterpreterImpl.kt:72:49 Class 'com.google.ai.edge.litert.TensorBuffer' was compiled with an incompatible version of Kotlin. The actual metadata version is 2.4.0, but the compiler version 2.2.0 can read versions up to 2.3.0.
e: file:///home/runner/work/biometric-sdk-samples/biometric-sdk-samples/sdk/src/androidMain/kotlin/net/iriscan/sdk/tf/InterpreterImpl.kt:108:19 Class 'com.google.ai.edge.litert.CompiledModel.Options' was compiled with an incompatible version of Kotlin. The actual metadata version is 2.4.0, but the compiler version 2.2.0 can read versions up to 2.3.0.
e: file:///home/runner/work/biometric-sdk-samples/biometric-sdk-samples/sdk/src/androidMain/kotlin/net/iriscan/sdk/tf/InterpreterImpl.kt:108:41 Class 'com.google.ai.edge.litert.Accelerator' was compiled with an incompatible version of Kotlin. The actual metadata version is 2.4.0, but the compiler version 2.2.0 can read versions up to 2.3.0.
e: file:///home/runner/work/biometric-sdk-samples/biometric-sdk-samples/sdk/src/androidMain/kotlin/net/iriscan/sdk/tf/InterpreterImpl.kt:108:58 Class 'com.google.ai.edge.litert.CompiledModel.Options' was compiled with an incompatible version of Kotlin. The actual metadata version is 2.4.0, but the compiler version 2.2.0 can read versions up to 2.3.0.
e: file:///home/runner/work/biometric-sdk-samples/biometric-sdk-samples/sdk/src/androidMain/kotlin/net/iriscan/sdk/tf/InterpreterImpl.kt:108:64 Class 'com.google.ai.edge.litert.CompiledModel.Options' was compiled with an incompatible version of Kotlin. The actual metadata version is 2.4.0, but the compiler version 2.2.0 can read versions up to 2.3.0.
e: file:///home/runner/work/biometric-sdk-samples/biometric-sdk-samples/sdk/src/androidMain/kotlin/net/iriscan/sdk/tf/InterpreterImpl.kt:109:9 Class 'com.google.ai.edge.litert.CompiledModel.CpuOptions' was compiled with an incompatible version of Kotlin. The actual metadata version is 2.4.0, but the compiler version 2.2.0 can read versions up to 2.3.0.
e: file:///home/runner/work/biometric-sdk-samples/biometric-sdk-samples/sdk/src/androidMain/kotlin/net/iriscan/sdk/tf/InterpreterImpl.kt:109:9 Class 'com.google.ai.edge.litert.CompiledModel.Options' was compiled with an incompatible version of Kotlin. The actual metadata version is 2.4.0, but the compiler version 2.2.0 can read versions up to 2.3.0.
e: file:///home/runner/work/biometric-sdk-samples/biometric-sdk-samples/sdk/src/androidMain/kotlin/net/iriscan/sdk/tf/InterpreterImpl.kt:109:22 Class 'com.google.ai.edge.litert.CompiledModel.CpuOptions' was compiled with an incompatible version of Kotlin. The actual metadata version is 2.4.0, but the compiler version 2.2.0 can read versions up to 2.3.0.
e: file:///home/runner/work/biometric-sdk-samples/biometric-sdk-samples/sdk/src/androidMain/kotlin/net/iriscan/sdk/tf/InterpreterImpl.kt:111:12 Class 'com.google.ai.edge.litert.CompiledModel' was compiled with an incompatible version of Kotlin. The actual metadata version is 2.4.0, but the compiler version 2.2.0 can read versions up to 2.3.0.
e: file:///home/runner/work/biometric-sdk-samples/biometric-sdk-samples/sdk/src/androidMain/kotlin/net/iriscan/sdk/tf/InterpreterImpl.kt:111:30 Class 'com.google.ai.edge.litert.CompiledModel' was compiled with an incompatible version of Kotlin. The actual metadata version is 2.4.0, but the compiler version 2.2.0 can read versions up to 2.3.0.
e: file:///home/runner/work/biometric-sdk-samples/biometric-sdk-samples/sdk/src/androidMain/kotlin/net/iriscan/sdk/tf/InterpreterImpl.kt:111:30 Class 'com.google.ai.edge.litert.CompiledModel.Options' was compiled with an incompatible version of Kotlin. The actual metadata version is 2.4.0, but the compiler version 2.2.0 can read versions up to 2.3.0.
e: file:///home/runner/work/biometric-sdk-samples/biometric-sdk-samples/sdk/src/androidMain/kotlin/net/iriscan/sdk/tf/InterpreterImpl.kt:111:30 Class 'com.google.ai.edge.litert.Environment' was compiled with an incompatible version of Kotlin. The actual metadata version is 2.4.0, but the compiler version 2.2.0 can read versions up to 2.3.0.
e: file:///home/runner/work/biometric-sdk-samples/biometric-sdk-samples/sdk/src/androidMain/kotlin/net/iriscan/sdk/tf/InterpreterImpl.kt:111:30 Class 'com.google.ai.edge.litert.CompiledModel.Companion' was compiled with an incompatible version of Kotlin. The actual metadata version is 2.4.0, but the compiler version 2.2.0 can read versions up to 2.3.0.
e: file:///home/runner/work/biometric-sdk-samples/biometric-sdk-samples/sdk/src/androidMain/kotlin/net/iriscan/sdk/tf/InterpreterImpl.kt:111:70 Class 'com.google.ai.edge.litert.CompiledModel.Options' was compiled with an incompatible version of Kotlin. The actual metadata version is 2.4.0, but the compiler version 2.2.0 can read versions up to 2.3.0.
* What went wrong:
BUILD FAILED in 3m 14s
```

### java
| modality | encoded | comparisons as expected |
|---|---|---|
| iris | 12 / 12 | 66 / 66 |

Failures: none

### jvm

## SDK samples on the JVM

### Image decoder: 0 of 0 PNG/BMP files decoded exactly as ImageIO does

### iris: 12 of 12 images encoded, 66 of 66 comparisons as expected

Same person: 12 of 12 match, scores 0.707 to 0.991. Different people: 54 of 54 do not match, scores 0.522 to 0.624. Average encoding time 223 ms.

### face: 8 of 8 images encoded, 28 of 28 comparisons as expected

Same person: 4 of 4 match, scores 0.285 to 0.429. Different people: 24 of 24 do not match, scores 1.239 to 1.569. Average encoding time 210 ms.

All expectations met.

### web
| modality | encoded | comparisons as expected |
|---|---|---|
| iris | 12 / 12 | 66 / 66 |
| face | 8 / 8 | 28 / 28 |

Failures: none

