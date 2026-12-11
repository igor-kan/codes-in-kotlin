# Merge Sort Inversion Counter (`merge_sort_inversions_kt_d69`)

> Category: **Divide and Conquer** | Language: **Kotlin 2.0**

## Overview

Counts inversions in a sequence during a stable top-down merge sort by adding the number of remaining left-half elements whenever a right-half element is merged first.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(N log N) merge-sort recursion with O(N) merge work per level` |
| **Space Complexity** | `O(N) auxiliary merge buffer` |

## Mathematical & Safety Invariants

- The count equals the quadratic brute-force total and is zero exactly for sorted input.

## Module Architecture

| File | Lifecycle Role |
| :--- | :--- |
| `Types.kt` | Stage 01 |
| `Errors.kt` | Stage 02 |
| `Contract.kt` | Stage 03 |
| `Core.kt` | Stage 04 |
| `Validation.kt` | Stage 05 |
| `FastPath.kt` | Stage 06 |
| `Concurrent.kt` | Stage 07 |
| `Invariants.kt` | Stage 08 |
| `UnitTests.kt` | Stage 09 |
| `PropertyTests.kt` | Stage 10 |
| `Benchmark.kt` | Stage 11 |
| `README.md` | Stage 12 |

## Verification & Execution Example

```text
kotlinc *.kt -include-runtime -d module.jar && java -jar module.jar
```

---
© 2026 Igor Kan
