# Rabin-Karp Rolling-Hash Pattern Finder (`rabin_karp_kt_d69`)

> Category: **String Algorithms** | Language: **Kotlin 2.0**

## Overview

Finds every pattern occurrence by maintaining a polynomial rolling hash of the text window, comparing it against the pattern hash, and confirming candidates with a direct character comparison.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(N + M) expected rolling-hash scan with O(M) verification per hit` |
| **Space Complexity** | `O(1) auxiliary hash state plus the hit list` |

## Mathematical & Safety Invariants

- Every reported offset is a true occurrence and agrees with a naive scan.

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
