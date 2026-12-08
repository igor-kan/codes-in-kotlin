# Greedy Egyptian Fraction Decomposer (`egyptian_fraction_kt_d66`)

> Category: **Number Theory** | Language: **Kotlin 2.0**

## Overview

Expands a positive rational into a sum of distinct unit fractions with the classic greedy rule that repeatedly subtracts the largest unit fraction not exceeding the remaining value, reducing the residual at each step.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(P) ceiling divisions for an expansion with P unit fractions` |
| **Space Complexity** | `O(P) denominator list plus constant reduction state` |

## Mathematical & Safety Invariants

- The produced denominators strictly increase and the unit-fraction sum equals the reduced input ratio.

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
