# Bron-Kerbosch Pivot Maximal Clique Enumerator (`bron_kerbosch_cliques_kt_d65`)

> Category: **Graph Algorithms** | Language: **Kotlin 2.0**

## Overview

Enumerates all maximal cliques of an undirected graph with the Bron-Kerbosch algorithm and pivoting, keeping the recursive candidate, chosen, and excluded vertex sets in sync.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(3^(V/3)) worst-case pivoted branch-and-bound clique enumeration` |
| **Space Complexity** | `O(V^2) adjacency matrix plus recursion sets` |

## Mathematical & Safety Invariants

- Every reported clique is pairwise adjacent and maximal, and no two reported cliques are equal.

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
