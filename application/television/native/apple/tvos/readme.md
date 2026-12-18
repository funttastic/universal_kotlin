# Universal Kotlin

## Application -> Television -> Native -> Apple -> tvOS

Module with a Kotlin framework embedded by a tvOS application shell. It reuses the core of the universal hierarchy.

The framework exposes `universalExampleValue()` and `printUniversalExample()` to the application shell that embeds
it, so the shell shows the message of the universal hierarchy.

## Building and testing

```bash
./gradlew :application-television-native-apple-tvos:universalVerify
```

The framework is linked on a macOS host with Xcode. On every other host the compilation of the Kotlin sources is
still verified.

## Tests

`ExampleTests` checks the hierarchy reused by the module.
