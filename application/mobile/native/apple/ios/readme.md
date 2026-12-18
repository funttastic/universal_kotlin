# Universal Kotlin

## Application -> Mobile -> Native -> Apple -> iOS

Module with a Kotlin framework embedded by an iOS application shell. It reuses the hierarchy of the common and
library modules of the project.

The framework exposes `universalExampleValue()` and `printUniversalExample()` to the application shell that embeds
it, so the shell shows the message of the universal hierarchy.

## Building and testing

```bash
./gradlew :application-mobile-native-apple-ios:universalVerify
```

The framework is linked on a macOS host with Xcode. On every other host the compilation of the Kotlin sources is
still verified.

## Tests

`ExampleTests` checks the hierarchy reused by the module.
