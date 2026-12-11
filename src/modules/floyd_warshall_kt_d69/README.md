# Floyd-Warshall All-Pairs Shortest Paths (`floyd_warshall_kt_d69`)

> Category: **Graph Algorithms** | Language: **Kotlin 2.0**

## Overview

Computes all-pairs shortest distances on an undirected non-negative weighted graph by relaxing every ordered vertex triple, retaining the smaller of the direct and two-leg path distances.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(V^3) dynamic-programming transitive closure over V vertices` |
| **Space Complexity** | `O(V^2) distance matrix` |

## Mathematical & Safety Invariants

- The distance matrix is symmetric, has zero diagonal, and obeys the triangle inequality.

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
