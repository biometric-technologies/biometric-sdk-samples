# Samples for auto/models-android-16kb-pages

Commit 7f73baa0730d619d3bc30a57e26143462d3896bb of biometric-sdk-samples, biometric-sdk iris-v2, run https://github.com/biometric-technologies/biometric-sdk-samples/actions/runs/47144443206
Jobs: jvm success, java/web/c success, android success, ios skipped

### android
| modality | encoded | comparisons as expected |
|---|---|---|
| iris | 12 / 12 | 66 / 66 |
| face | 8 / 8 | 28 / 28 |
| face liveness (photo) | 8 / 8 scored | - |
 
Failures: none
 
Face distances:
- face-001-neutral-front / face-001-smiling-front 0.3642
- face-001-neutral-front / face-004-neutral-front 1.5823
- face-001-neutral-front / face-004-smiling-front 1.5615
- face-001-neutral-front / face-005-neutral-front 1.4216
- face-001-neutral-front / face-005-smiling-front 1.4579
- face-001-neutral-front / face-008-neutral-front 1.2436
- face-001-neutral-front / face-008-smiling-front 1.1969
- face-001-smiling-front / face-004-neutral-front 1.5656
- face-001-smiling-front / face-004-smiling-front 1.5398
- face-001-smiling-front / face-005-neutral-front 1.3985
- face-001-smiling-front / face-005-smiling-front 1.4305
- face-001-smiling-front / face-008-neutral-front 1.2710
- face-001-smiling-front / face-008-smiling-front 1.2148
- face-004-neutral-front / face-004-smiling-front 0.3671
- face-004-neutral-front / face-005-neutral-front 1.4949
- face-004-neutral-front / face-005-smiling-front 1.4980
- face-004-neutral-front / face-008-neutral-front 1.5503
- face-004-neutral-front / face-008-smiling-front 1.5496
- face-004-smiling-front / face-005-neutral-front 1.4964
- face-004-smiling-front / face-005-smiling-front 1.5000
- face-004-smiling-front / face-008-neutral-front 1.5305
- face-004-smiling-front / face-008-smiling-front 1.5191
- face-005-neutral-front / face-005-smiling-front 0.1941
- face-005-neutral-front / face-008-neutral-front 1.2840
- face-005-neutral-front / face-008-smiling-front 1.2842
- face-005-smiling-front / face-008-neutral-front 1.2818
- face-005-smiling-front / face-008-smiling-front 1.2836
- face-008-neutral-front / face-008-smiling-front 0.2337
Emulator: API 34, page size 4096 bytes

### java
| modality | encoded | comparisons as expected |
|---|---|---|
| iris | 12 / 12 | 66 / 66 |

Failures: none

### jvm

## SDK samples on the JVM

### Image decoder: 0 of 0 PNG/BMP files decoded exactly as ImageIO does

### iris: 12 of 12 images encoded, 66 of 66 comparisons as expected

Same person: 12 of 12 match, scores 0.707 to 0.991. Different people: 54 of 54 do not match, scores 0.522 to 0.624. Average encoding time 316 ms.

### face: 8 of 8 images encoded, 28 of 28 comparisons as expected

Same person: 4 of 4 match, scores 0.285 to 0.429. Different people: 24 of 24 do not match, scores 1.239 to 1.569. Average encoding time 188 ms.

All expectations met.

### web
| modality | encoded | comparisons as expected |
|---|---|---|
| iris | 12 / 12 | 66 / 66 |
| face | 8 / 8 | 28 / 28 |

Failures: none

