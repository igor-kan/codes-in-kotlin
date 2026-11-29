# Sparse Table Idempotent Range Minimum Query (`sparse_table_rmq_kt_d62`)

> Category: **Range Queries** | Language: **Kotlin 2.0**

## Overview

Precomputes power-of-two block extrema so any range minimum or maximum can be answered by combining two overlapping blocks of the largest fitting length.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(N log N) preprocessing plus O(1) overlapping-block queries` |
| **Space Complexity** | `O(N log N)` |

## Mathematical & Safety Invariants

- Each query reproduces the exact extremum of the queried slice and supports both minimum and maximum modes.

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
