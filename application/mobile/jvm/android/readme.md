# Universal Kotlin

## Application -> Mobile -> JVM -> Android

Module with an Android application. The activity shows the hierarchy reused by the module, which comes from the JVM
artifacts of the Kotlin libraries of the project.

The activity is written in Java because the Kotlin support built into the Android Gradle plugin cannot be used while
the Kotlin Gradle plugin of the project is on the build classpath, and the Kotlin Gradle plugin cannot configure
Android targets on the Android Gradle plugin 9. The `android.builtInKotlin` property is disabled in `gradle.properties`
for that reason.

## Building and testing

```bash
./gradlew :application-mobile-jvm-android:universalVerify
```

## Running

```bash
./gradlew :application-mobile-jvm-android:assembleDebug
```

## Prerequisites

The Android SDK must be pointed by `local.properties` or by the `ANDROID_HOME` environment variable. A template of
`local.properties` is available at `local.properties.template`.

## Tests

`ExampleMessageTests` checks the hierarchy reused by the module.
