# Bounded Access-Order LinkedHashMap LRU Eviction Cache (`lru_cache_linked_d57`)

> Category: **Caching** | Language: **Kotlin 2.0**

## Overview

Wraps JVM accessOrder LinkedHashMap semantics inside a deterministic bounded LRU store evicting stalest entries cleanly.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(1) get and put` |
| **Space Complexity** | `O(C)` |

## Mathematical & Safety Invariants

- Cache cardinality remains <= capacity and recently read entries resist eviction.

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
