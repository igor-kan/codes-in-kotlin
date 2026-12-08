# Matrix-Chain Multiplication Order Dynamic Program (`matrix_chain_order_kt_d67`)

> Category: **Dynamic Programming** | Language: **Kotlin 2.0**

## Overview

Finds the parenthesization of a matrix chain that minimizes total scalar multiplications with the classic interval recurrence over split positions, returning both the optimal cost and the recorded split table.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(N^3) interval dynamic program choosing split points for N matrices` |
| **Space Complexity** | `O(N^2) best-cost and split tables` |

## Mathematical & Safety Invariants

- A single matrix costs nothing and the optimal cost never exceeds the chained left-to-right product cost.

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
