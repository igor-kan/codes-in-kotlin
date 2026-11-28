# Gale-Shapley Stable Marriage Matcher (`stable_marriage_gale_kt_d61`)

> Category: **Matching** | Language: **Kotlin 2.0**

## Overview

Computes the proposer-optimal stable matching for two equally sized preference groups, letting each free proposer advance down its list while receivers keep the better-ranked suitor.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(N^2) proposals with constant-time preference rank lookups` |
| **Space Complexity** | `O(N^2) rank tables plus O(N) partner arrays` |

## Mathematical & Safety Invariants

- The returned matching is a bijection and contains no blocking pair according to both preference orders.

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
