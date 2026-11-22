# Mutable Weighted Key-Value MapSum Prefix Trie (`trie_prefix_score_d57`)

> Category: **Prefix Aggregation** | Language: **Kotlin 2.0**

## Overview

Maintains mutable string->integer mappings inside a prefix trie aggregating exact subtree weights when keys are overwritten.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(|key|) insert update and O(|prefix|) sum query` |
| **Space Complexity** | `O(sum(|keys|))` |

## Mathematical & Safety Invariants

- Overwriting an existing key adjusts all ancestor prefix weights by exact delta.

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
