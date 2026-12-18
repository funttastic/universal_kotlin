# Universal Kotlin

## Application -> Backend -> JVM -> Spring Boot

Module with a Spring Boot application of the Java Virtual Machine. It serves the hierarchy reused by the module as a
responsive HTML document at `http://localhost:10001/example/exampleMethod`.

## Building and testing

```bash
./gradlew :application-backend-jvm-spring-boot:universalVerify
```

## Running

```bash
./gradlew :application-backend-jvm-spring-boot:bootRun
```

## Tests

- `ApplicationTests` starts the Spring context of the application.
- `ExampleControllerTests` checks the message served by the controller.
- `ExampleTests` checks the hierarchy reused by the module.
