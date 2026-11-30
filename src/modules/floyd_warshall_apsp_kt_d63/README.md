# Floyd-Warshall All-Pairs Shortest Path Kernel (`floyd_warshall_apsp_kt_d63`)

> Category: **Graph Algorithms** | Language: **Kotlin 2.0**

## Overview

Computes shortest-path distances between every ordered pair of vertices by iteratively allowing each intermediate vertex to relax all source-destination pairs.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(V^3) triple-loop dynamic programming relaxation` |
| **Space Complexity** | `O(V^2) distance matrix` |

## Mathematical & Safety Invariants

- Distances respect the triangle inequality through every intermediate vertex and unreachable pairs retain the sentinel infinity value.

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
