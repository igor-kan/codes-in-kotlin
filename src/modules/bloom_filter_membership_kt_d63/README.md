# Bloom Filter Probabilistic Membership Sketch (`bloom_filter_membership_kt_d63`)

> Category: **Probabilistic Structures** | Language: **Kotlin 2.0**

## Overview

Tracks set membership with a fixed-size bit table and several independent hash probes, guaranteeing no false negatives while allowing a controlled false-positive rate.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(H) hashing per insert and O(H) bit probes per query` |
| **Space Complexity** | `O(B) fixed bit table` |

## Mathematical & Safety Invariants

- Every inserted key is always reported present and a freshly cleared filter reports no key as present.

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
