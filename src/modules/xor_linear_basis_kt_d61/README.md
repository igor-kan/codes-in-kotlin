# GF(2) XOR Linear Basis Extremum Solver (`xor_linear_basis_kt_d61`)

> Category: **Linear Algebra** | Language: **Kotlin 2.0**

## Overview

Maintains a row-echelon XOR basis over 63-bit non-negative vectors to answer maximal and minimal subset-XOR queries, insertions, and span rank in linear time per word.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(B) insertion and O(B) greedy extremum per 64-bit word` |
| **Space Complexity** | `O(B) pivot basis with B = 63` |

## Mathematical & Safety Invariants

- Maximal subset XOR matches brute-force enumeration and every inserted value is representable in the resulting basis.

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
