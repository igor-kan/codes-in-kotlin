# Bellman-Ford Shortest Paths with Negative-Cycle Detection (`bellman_ford_neg_kt_d61`)

> Category: **Shortest Paths** | Language: **Kotlin 2.0**

## Overview

Computes single-source shortest distances on directed graphs with negative edge weights and reports whether any negative-weight cycle is reachable from the source.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(V * E) relaxation rounds with early exit` |
| **Space Complexity** | `O(V + E)` |

## Mathematical & Safety Invariants

- Relaxed distances satisfy every edge inequality and negative cycles are flagged exactly when reachable.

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
