# Kadane Maximum-Subarray and Range Solver (`kadane_max_subarray_kt_d63`)

> Category: **Dynamic Programming** | Language: **Kotlin 2.0**

## Overview

Finds the maximum contiguous subarray sum with Kadane's recurrence and additionally returns the inclusive index range of the optimal window when requested.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(N) single-pass running-sum recurrence` |
| **Space Complexity** | `O(1) auxiliary state` |

## Mathematical & Safety Invariants

- The reported best sum equals the maximum over all contiguous windows and the returned range actually attains that sum.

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
