# Universal Kotlin

## Common -> Single Source

Common module that uses a single source folder: every platform family lives under `src/main/kotlin` and
`src/test/kotlin`, in the folder of the family.

It is published to the local Maven repository by the `publishToMavenLocal` task and it supports every platform of
the project: JVM, JavaScript, WebAssembly, Linux, macOS, iOS and MinGW.

## Building and testing

```bash
./gradlew :common-single-source:universalVerify
```

## Sources

```
src/main/kotlin/com/company/team/project/common/single_source/
	common/    hierarchy of every platform
	native/    hierarchy of the Kotlin/Native platforms, reusing `common`
	apple/     hierarchy of the Apple platforms, reusing `native`
	ios/       hierarchy of iOS, reusing `apple`
	macos/     hierarchy of macOS, reusing `apple`
	linux/     hierarchy of Linux, reusing `native`
	mingw/     hierarchy of MinGW, reusing `native`
	jvm/       hierarchy of the JVM platform, reusing `common`
	js/        hierarchy of the JavaScript platform, reusing `common`
	wasm_js/   hierarchy of the WebAssembly platform, reusing `common`
```
