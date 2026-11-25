# PriorityQueue Dijkstra Shortest Path with Parent Route Recovery (`dijkstra_route_kt_d60`)

> Category: **Shortest Paths** | Language: **Kotlin 2.0**

## Overview

Computes minimum non-negative edge cost paths and reconstructs the explicit ordered vertex hop list from source to target.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O((V + E) log V) binary-heap edge relaxation` |
| **Space Complexity** | `O(V + E)` |

## Mathematical & Safety Invariants

- Reconstructed route vertices sum identically to reported shortest distance.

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
