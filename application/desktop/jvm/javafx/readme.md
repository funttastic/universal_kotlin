# Universal Kotlin

## Application -> Desktop -> JVM -> JavaFX

Module with a desktop application of the Java Virtual Machine with JavaFX. The window shows the hierarchy reused by
the module.

## Building and testing

```bash
./gradlew :application-desktop-jvm-javafx:universalVerify
```

## Running

```bash
./gradlew :application-desktop-jvm-javafx:run
```

The JavaFX artifacts of the host operating system are declared in the build script, so the application runs with the
`run` task on Windows, Linux and macOS.

## Tests

`ExampleTests` checks the hierarchy reused by the module.
