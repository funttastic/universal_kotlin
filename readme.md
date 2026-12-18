<p align="center">
	<a href="https://github.com/funttastic/universal-kotlin">
		<img src="https://raw.githubusercontent.com/funttastic/universal-kotlin/development/resources/design/logo/logo.png" alt="Universal Kotlin Logo" width="180" height="180">
	</a>
</p>

<h3 align="center">Universal Kotlin</h3>

<h4 align="center">One language to rule them all!</h4>

<br/>

## Overview

Universal Kotlin is a Kotlin Multiplatform project that aims to run on the most popular platforms using just
Kotlin. Every module, every target and every source set of the project is a node of the same hierarchy: a node
declares its own identifier and reuses the hierarchy of the nodes below it, so any application is able to print the
complete chain of modules and platforms that compose it.

Nothing in the project is specific to one application: the modules share the hierarchy, the convention plugins
share the build configuration, and the applications only add what is particular to their platform.

## Architecture

- [build-logic](build-logic): convention plugins and the registry of the universal hierarchy
	- [universal-core](build-logic/universal-core): the registry of the modules and the platforms, and the
	  convention plugins of the root project
	- [universal-kotlin](build-logic/universal-kotlin): the convention plugins of the Kotlin modules
- common
	- [core](common/core): the hierarchy shared by every module (`UniversalExample`, `formatOutput`)
	- [multiple_sources](common/multiple_sources): common module using the multiplatform source folders
	- [single_source](common/single_source): common module using a single source folder
- library
	- [multiple_sources](library/multiple_sources): multiplatform library using the multiplatform source folders
	- [single_source](library/single_source): multiplatform library using a single source folder
- application
	- backend
		- js
			- [ ] [express](application/backend/js/express): Express API application (not implemented yet)
		- jvm
			- [x] [spring_boot](application/backend/jvm/spring_boot): Spring Boot API application
	- browser
		- js
			- spa
				- [x] [react](application/browser/js/spa/react): single page application with React
			- [x] [vanilla](application/browser/js/vanilla): vanilla JavaScript application
		- webassembly
			- [x] [wasm_js](application/browser/webassembly/wasm_js): WebAssembly application
	- desktop
		- jvm
			- [x] [javafx](application/desktop/jvm/javafx): JavaFX application for Windows, Linux and macOS
	- mobile
		- jvm
			- [x] [android](application/mobile/jvm/android): Android application
		- native
			- apple
				- [x] [ios](application/mobile/native/apple/ios): iOS framework embedded by an application shell
	- script
		- jvm
			- [x] [script](application/script/jvm/script): script application of the Java Virtual Machine
	- television
		- native
			- apple
				- [x] [tvos](application/television/native/apple/tvos): tvOS framework embedded by an application shell
	- terminal
		- jvm
			- [x] [terminal](application/terminal/jvm/terminal): terminal application
	- watch
		- native
			- apple
				- [x] [watchos](application/watch/native/apple/watchos): watchOS framework embedded by an application shell

This structure is also available in the diagram of the [diagrams](resources/architecture/diagram) folder, generated
by the `universalArchitecture` task.

## The hierarchy

### The modules

The taxonomy lives in the registry of the [universal-core](build-logic/universal-core) build:
`com.company.team.project.universal.UniversalModule`. Each entry declares its folder, its parent and its title, and
everything else — the Gradle project name, the path, the Maven coordinates — is derived from them.

The registry is validated by the tests of the build: every module of the registry declares a build script, every
build script belongs to a module of the registry, and every parent is declared before its children. Run
`./gradlew universalModules` to print the hierarchy.

### The platforms

`com.company.team.project.universal.UniversalPlatform` is the registry of the platforms a module can be compiled
to. It mirrors the source sets the Kotlin Multiplatform default hierarchy template creates, so the intermediate
source sets (`nativeMain`, `appleMain`, `iosMain`, and so on) are reused by every module that supports the same
platform family.

| Platform | Target | Host of the compilation |
| --- | --- | --- |
| JVM | `jvm` | every host |
| JavaScript | `js` | every host |
| WebAssembly | `wasmJs` | every host |
| Linux x64 | `linuxX64` | Linux and macOS |
| Linux ARM64 | `linuxArm64` | Linux and macOS |
| macOS ARM64 | `macosArm64` | macOS |
| iOS | `iosX64`, `iosArm64`, `iosSimulatorArm64` | macOS |
| tvOS | `tvosArm64`, `tvosSimulatorArm64` | macOS |
| watchOS | `watchosArm64`, `watchosSimulatorArm64` | macOS |
| MinGW x64 | `mingwX64` | Windows |

### The sources

Every node of the hierarchy extends `UniversalExampleNode` from [common/core](common/core) and declares its own
identifier and the nodes it reuses:

```kotlin
object ExampleObject : UniversalExampleNode(
	exampleIdentifier = "com.company.team.project.library.single_source.jvm",
	parents = listOf(
		com.company.team.project.library.single_source.common.ExampleObject,
		com.company.team.project.common.single_source.jvm.ExampleObject,
		com.company.team.project.common.multiple_sources.jvm.ExampleObject,
	),
)
```

An application reuses the nodes of the common and library modules, so its message always contains the complete
hierarchy. The message is printed by `formatOutput`, which also formats it for the medium: plain text, a responsive
HTML fragment or a terminal banner.

### The build

Modules apply one convention plugin and declare what is particular to them:

```kotlin
plugins {
	id("com.company.team.project.universal.kotlin-multiplatform")
	id("maven-publish")
}

universal {
	module = UniversalModule.commonSingleSource
	sourceLayout = UniversalSourceLayout.SINGLE_SOURCE
	artifactKind = UniversalArtifactKind.LIBRARY
	description = "Universal Kotlin common library using a single source folder."
	platforms(UniversalPlatform.library)
	dependsOn(UniversalModule.commonCore)
}
```

The convention plugin derives the rest: coordinates, targets, source folders, tests, publications and the
`universalVerify` task of the module.

## Getting Started

### Prerequisites

- [JDK 21](https://adoptium.net/) (Gradle provisions it when the host has no matching JDK)
- [Android SDK](https://developer.android.com/studio#command-line-tools-only) for the Android application, pointed
  by `local.properties` or by the `ANDROID_HOME` environment variable
- [Chrome or Chromium](https://www.google.com/chrome/) for the browser tests
- [Graphviz](https://graphviz.org/) to render the architecture diagram
- [Xcode](https://developer.apple.com/xcode/) on macOS to link the Apple frameworks

### Building and testing

```bash
# builds every module, tests every target and builds every artifact
./gradlew testEverything

# tests every aspect of the project: builds, runs every application and checks
# the rendered pages in a real browser
resources/scripts/test_everything.sh

# a single module
./gradlew :library-single-source:universalVerify

# the hierarchy of the modules and its diagram
./gradlew universalModules universalArchitecture
```

The verification script writes the screenshots of every browser application, in every viewport, to the
`temporary/verification/screenshots` folder.

### Running an application

```bash
# script and terminal applications
./gradlew :application-script-jvm-script:run
./gradlew :application-terminal-jvm-terminal:run

# desktop application
./gradlew :application-desktop-jvm-javafx:run

# backend application, served at http://localhost:10001/example/exampleMethod
./gradlew :application-backend-jvm-spring-boot:bootRun

# browser applications, served by the development server of the Kotlin plugin
./gradlew :application-browser-js-vanilla:jsBrowserDevelopmentRun
./gradlew :application-browser-js-spa-react:jsBrowserDevelopmentRun
./gradlew :application-browser-webassembly-wasm-js:wasmJsBrowserDevelopmentRun

# Android application
./gradlew :application-mobile-jvm-android:assembleDebug
```

The distributions of the browser applications are also written to their `build/dist` folders by the
`jsBrowserDistribution` and `wasmJsBrowserDistribution` tasks.

## Built With

* [Kotlin](https://kotlinlang.org/) (`2.5.0`)
* [Gradle](https://gradle.org/) (`9.9.4`)

The versions of the dependencies are declared in [gradle/libs.versions.toml](gradle/libs.versions.toml).

## FAQ

Please take a look at this documentation file for the [Frequently Asked Questions](resources/documentation/faq.md).

## Authors

### Creator

<a href="https://www.linkedin.com/in/daniloaraujosilva">
<img align="left" width="60" height="60" src="https://avatars2.githubusercontent.com/u/1139202?s=88&v=4" />

<p>
	<br/>
	<strong>Danilo Araújo Silva</strong></i>
</p>
</a>

<br/>

## Acknowledgments

We would like to thank [all Kotlin's contributors](https://github.com/JetBrains/kotlin/graphs/contributors),
which are doing a very good job. Thanks a lot!

## License

Licensed under the Apache License 2.0.

See [license](license.md) for more information.
