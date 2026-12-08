# Move-to-Front Byte Transform Codec (`move_to_front_codec_kt_d66`)

> Category: **Data Compression** | Language: **Kotlin 2.0**

## Overview

Encodes text by emitting the current position of each byte in a self-adjusting alphabet and moving that symbol to the front, then decodes the index stream by mirroring the same recency updates.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(N * A) symbol search over N bytes and alphabet size A` |
| **Space Complexity** | `O(A) mutable alphabet plus the output index array` |

## Mathematical & Safety Invariants

- Decoding the encoded index stream reproduces the original text and every emitted index lies inside the alphabet range.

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
