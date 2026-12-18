# Universal Kotlin

## Common -> Multiple Sources

Common module that uses the multiplatform source folders: every source set lives in `src/<source set>/kotlin`, and
the intermediate source sets created by the Kotlin Multiplatform default hierarchy template are reused.

It is published to the local Maven repository by the `publishToMavenLocal` task and it supports every platform of
the project: JVM, JavaScript, WebAssembly, Linux, macOS, iOS and MinGW.

## Building and testing

```bash
./gradlew :common-multiple-sources:universalVerify
```

## Sources

```
src/commonMain/    hierarchy of every platform
src/nativeMain/    hierarchy of the Kotlin/Native platforms, reusing `commonMain`
src/appleMain/     hierarchy of the Apple platforms, reusing `nativeMain`
src/iosMain/       hierarchy of iOS, reusing `appleMain`
src/macosMain/     hierarchy of macOS, reusing `appleMain`
src/linuxMain/     hierarchy of Linux, reusing `nativeMain`
src/mingwMain/     hierarchy of MinGW, reusing `nativeMain`
src/jvmMain/       hierarchy of the JVM platform, reusing `commonMain`
src/jsMain/        hierarchy of the JavaScript platform, reusing `commonMain`
src/wasmJsMain/    hierarchy of the WebAssembly platform, reusing `commonMain`
```
