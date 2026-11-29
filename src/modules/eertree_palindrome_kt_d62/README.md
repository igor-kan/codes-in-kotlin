# Eertree Palindromic Tree Distinct Palindrome Counter (`eertree_palindrome_kt_d62`)

> Category: **String Algorithms** | Language: **Kotlin 2.0**

## Overview

Builds a palindromic tree over a string by extending the longest extendable palindromic suffix at each position, creating nodes for new distinct palindromes and linking them to their longest proper suffix palindrome.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(N) online palindrome suffix extension with link jumps` |
| **Space Complexity** | `O(N) palindrome nodes` |

## Mathematical & Safety Invariants

- The node count minus the two roots equals the number of distinct palindromic substrings of the text.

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
