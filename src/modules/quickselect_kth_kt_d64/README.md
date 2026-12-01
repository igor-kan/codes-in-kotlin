# Quickselect Order-Statistic Kth Element Selector (`quickselect_kth_kt_d64`)

> Category: **Selection** | Language: **Kotlin 2.0**

## Overview

Selects the k-th smallest element of an integer array in expected linear time with an iterative median pivot partition that discards the half that cannot contain the target rank.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(N) expected partition-driven selection` |
| **Space Complexity** | `O(log N) expected recursion depth in place` |

## Mathematical & Safety Invariants

- The returned value equals the sorted array entry at rank k for every valid k and duplicate-heavy inputs are handled by the two-pointer partition.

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
