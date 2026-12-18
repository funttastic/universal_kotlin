# Universal Kotlin

## Application -> Terminal -> JavaScript -> NodeJS

Planned module: a terminal/cli NodeJS application.

It uses the common modules as dependencies.

This module is not part of the build yet. To implement it, add an entry to the registry of the
[universal-core](../../../../build-logic/universal-core) build (`UniversalModule`), add the module to
`settings.gradle.kts`, and declare its build script with the
`com.company.team.project.universal.kotlin-multiplatform` convention plugin, as every other module does.
