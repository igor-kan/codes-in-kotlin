# Two-Satisfiability Implication Graph Solver (`two_sat_implication_kt_d65`)

> Category: **Satisfiability** | Language: **Kotlin 2.0**

## Overview

Solves Boolean two-variable-per-clause formulas by building the implication graph, contracting its strongly connected components, and rejecting formulas whose literal and negation share a component.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(V + E) implication-graph SCC decomposition` |
| **Space Complexity** | `O(V + E) literal graph and assignment storage` |

## Mathematical & Safety Invariants

- A returned assignment satisfies every stored clause and an unsatisfiable formula returns null.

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
