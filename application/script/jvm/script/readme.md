# Universal Kotlin

## Application -> Script -> JVM -> Script

Module with a script application of the Java Virtual Machine. It prints the hierarchy reused by the module and
serves as the starting point of a standalone application.

## Building and testing

```bash
./gradlew :application-script-jvm-script:universalVerify
```

## Running

```bash
./gradlew :application-script-jvm-script:run
```

## Tests

`ExampleTests` checks the hierarchy reused by the module.
