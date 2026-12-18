# Universal Kotlin

## Common -> Core

Module with the hierarchy shared by every module of the project: `UniversalExample`, `UniversalExampleNode` and
`formatOutput`, which prints the identifiers of the hierarchy as plain text, as a responsive HTML fragment or as a
terminal banner.

It is published to the local Maven repository by the `publishToMavenLocal` task and it supports every platform of
the project: JVM, JavaScript, WebAssembly, Linux, macOS, iOS and MinGW.

## Building and testing

```bash
./gradlew :common-core:universalVerify
```

