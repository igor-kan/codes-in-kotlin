# LZW Dictionary Compression and Expansion Codec (`lzw_compress_kt_d64`)

> Category: **Compression** | Language: **Kotlin 2.0**

## Overview

Compresses byte-oriented text with the Lempel-Ziv-Welch dictionary scheme and reconstructs it from integer codes, growing the phrase dictionary on both encode and decode passes.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(N) greedy dictionary encoding plus O(M) dictionary decoding` |
| **Space Complexity** | `O(D) dictionary entries for D distinct phrases` |

## Mathematical & Safety Invariants

- Round-tripping any ASCII text through compress and expand reproduces the exact original string and the empty input produces an empty code stream.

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
