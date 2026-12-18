# Universal Kotlin

## Library -> Multiple Sources

Multiplatform library that uses the multiplatform source folders. It reuses the hierarchy of the common modules.

It is published to the local Maven repository by the `publishToMavenLocal` task and it supports every platform of
the project: JVM, JavaScript, WebAssembly, Linux, macOS, iOS and MinGW.

## Building and testing

```bash
./gradlew :library-multiple-sources:universalVerify
```

