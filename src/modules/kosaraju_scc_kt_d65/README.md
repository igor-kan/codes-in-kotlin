# Kosaraju Two-Pass Strongly Connected Components (`kosaraju_scc_kt_d65`)

> Category: **Graph Algorithms** | Language: **Kotlin 2.0**

## Overview

Decomposes a directed graph into strongly connected components with Kosaraju's two-pass method, first recording finishing order and then flooding the transpose in reverse finishing order.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(V + E) forward finishing-order DFS plus transpose DFS` |
| **Space Complexity** | `O(V + E) forward and reverse adjacency storage` |

## Mathematical & Safety Invariants

- Every strongly connected component is reported exactly once and mutually reachable vertices share a component.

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
