# Ternary Search Tree Prefix Map with Ordered Keys (`ternary_search_tree_map_kt_d65`)

> Category: **Data Structures** | Language: **Kotlin 2.0**

## Overview

Stores string keys and long values in a ternary search tree where each node holds one character, a lower subtree, an equal subtree, and a higher subtree, enabling prefix sharing and ordered key enumeration.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(L) get and put for key length L over a ternary character tree` |
| **Space Complexity** | `O(total key characters) character nodes` |

## Mathematical & Safety Invariants

- Every key returned by the ordered enumeration maps back to its stored value and absent keys report null.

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
