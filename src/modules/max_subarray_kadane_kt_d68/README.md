# Kadane Maximum-Subarray Sum and Range Scanner (`max_subarray_kadane_kt_d68`)

> Category: **Array Algorithms** | Language: **Kotlin 2.0**

## Overview

Computes the maximum contiguous subarray sum with Kadane's recurrence and also reports the inclusive index range achieving that optimum while handling all-negative inputs.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(N) single left-to-right scan over N values` |
| **Space Complexity** | `O(1) running and best accumulators` |

## Mathematical & Safety Invariants

- The reported maximum equals the brute-force best subarray sum and its range is contiguous.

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
