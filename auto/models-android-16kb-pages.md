# Samples for auto/models-android-16kb-pages

Commit edc62db2a9de42e76d333c61a3fc3622b162f888 of biometric-sdk-samples, biometric-sdk auto/models-android-16kb-pages, run https://github.com/biometric-technologies/biometric-sdk-samples/actions/runs/47142819212
Jobs: jvm success, java/web/c success, android success, ios skipped

### android
| modality | encoded | comparisons as expected |
|---|---|---|
| iris | 12 / 12 | 66 / 66 |
| face | 8 / 8 | 28 / 28 |
| face liveness (photo) | 8 / 8 scored | - |
 
Failures: none
Emulator: API 35, page size 16384 bytes

### java
| modality | encoded | comparisons as expected |
|---|---|---|
| iris | 12 / 12 | 66 / 66 |

Failures: none

### jvm

## SDK samples on the JVM

### Image decoder: 0 of 0 PNG/BMP files decoded exactly as ImageIO does

### iris: 12 of 12 images encoded, 66 of 66 comparisons as expected

Same person: 12 of 12 match, scores 0.707 to 0.991. Different people: 54 of 54 do not match, scores 0.522 to 0.624. Average encoding time 244 ms.

### face: 8 of 8 images encoded, 28 of 28 comparisons as expected

Same person: 4 of 4 match, scores 0.285 to 0.429. Different people: 24 of 24 do not match, scores 1.239 to 1.569. Average encoding time 144 ms.

All expectations met.

### web
| modality | encoded | comparisons as expected |
|---|---|---|
| iris | 12 / 12 | 66 / 66 |
| face | 8 / 8 | 28 / 28 |

Failures: none

