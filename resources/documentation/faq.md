# Frequently Asked Questions

#### Are there any conventions being adopted in this project?

Yes. The modules, the platforms and the sources of the project follow the conventions of the universal hierarchy:

- `com.company.team.project.universal.UniversalModule` declares every module of the project and its parent.
- `com.company.team.project.universal.UniversalPlatform` declares every platform a module can be compiled to.
- Every node of the hierarchy extends `UniversalExampleNode` from `common/core` and reuses the nodes of the modules
  and of the platform families below it.

#### Why does the Android application not use Kotlin?

The Kotlin support built into the Android Gradle plugin cannot be used while the Kotlin Gradle plugin of the project
is on the build classpath, and the Kotlin Gradle plugin cannot configure Android targets on the Android Gradle plugin
9. The application is therefore written in Java and consumes the hierarchy of the project through the JVM artifacts
of the Kotlin libraries. The `android.builtInKotlin` property is disabled in `gradle.properties` for that reason.

#### Why is yarn not used for the JavaScript modules?

Yarn reads the `packageManager` field of the parent folders, so a project inside a workspace that declares another
package manager cannot run it. The project uses npm, declared by the `kotlin.js.yarn` property in `gradle.properties`.

#### Which platforms can be verified on which host?

The JVM, JavaScript and WebAssembly tests run on every host. The Kotlin/Native tests run only on the host the
platform belongs to: `linuxX64` and `linuxArm64` on Linux, `macosArm64`, `ios*`, `tvos*` and `watchos*` on macOS, and
`mingwX64` on Windows. The compilation of the other platforms is verified on every host.
