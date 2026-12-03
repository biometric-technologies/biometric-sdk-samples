# Samples for auto/models-android-16kb-pages

Commit 7f73baa0730d619d3bc30a57e26143462d3896bb of biometric-sdk-samples, biometric-sdk auto/models-android-16kb-pages, run https://github.com/biometric-technologies/biometric-sdk-samples/actions/runs/47144421960
Jobs: jvm success, java/web/c success, android success, ios skipped

### android
| modality | encoded | comparisons as expected |
|---|---|---|
| iris | 12 / 12 | 66 / 66 |
| face | 8 / 8 | 28 / 28 |
| face liveness (photo) | 8 / 8 scored | - |
 
Failures: none
 
Face distances:
- face-001-neutral-front / face-001-smiling-front 0.3629
- face-001-neutral-front / face-004-neutral-front 1.5835
- face-001-neutral-front / face-004-smiling-front 1.5610
- face-001-neutral-front / face-005-neutral-front 1.4270
- face-001-neutral-front / face-005-smiling-front 1.4566
- face-001-neutral-front / face-008-neutral-front 1.2445
- face-001-neutral-front / face-008-smiling-front 1.1997
- face-001-smiling-front / face-004-neutral-front 1.5678
- face-001-smiling-front / face-004-smiling-front 1.5438
- face-001-smiling-front / face-005-neutral-front 1.4032
- face-001-smiling-front / face-005-smiling-front 1.4307
- face-001-smiling-front / face-008-neutral-front 1.2717
- face-001-smiling-front / face-008-smiling-front 1.2178
- face-004-neutral-front / face-004-smiling-front 0.3626
- face-004-neutral-front / face-005-neutral-front 1.5109
- face-004-neutral-front / face-005-smiling-front 1.4976
- face-004-neutral-front / face-008-neutral-front 1.5518
- face-004-neutral-front / face-008-smiling-front 1.5502
- face-004-smiling-front / face-005-neutral-front 1.5171
- face-004-smiling-front / face-005-smiling-front 1.5037
- face-004-smiling-front / face-008-neutral-front 1.5455
- face-004-smiling-front / face-008-smiling-front 1.5341
- face-005-neutral-front / face-005-smiling-front 0.1911
- face-005-neutral-front / face-008-neutral-front 1.2822
- face-005-neutral-front / face-008-smiling-front 1.2833
- face-005-smiling-front / face-008-neutral-front 1.2804
- face-005-smiling-front / face-008-smiling-front 1.2838
- face-008-neutral-front / face-008-smiling-front 0.2337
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

Same person: 12 of 12 match, scores 0.707 to 0.991. Different people: 54 of 54 do not match, scores 0.522 to 0.624. Average encoding time 193 ms.

### face: 8 of 8 images encoded, 28 of 28 comparisons as expected

Same person: 4 of 4 match, scores 0.285 to 0.429. Different people: 24 of 24 do not match, scores 1.239 to 1.569. Average encoding time 96 ms.

All expectations met.

### web
| modality | encoded | comparisons as expected |
|---|---|---|
| iris | 12 / 12 | 66 / 66 |
| face | 8 / 8 | 28 / 28 |

Failures: none

