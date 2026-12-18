# Universal Kotlin

## Application -> Browser -> JavaScript -> Vanilla

Module with a browser application written in JavaScript without a user interface framework. It renders the
hierarchy reused by the module inside the `target` element of the page.

## Building and testing

```bash
./gradlew :application-browser-js-vanilla:universalVerify
```

## Running

```bash
./gradlew :application-browser-js-vanilla:jsBrowserDevelopmentRun

# or serve the distribution
./gradlew :application-browser-js-vanilla:jsBrowserDistribution
python3 -m http.server 10003 --directory application/browser/js/vanilla/build/dist/js/productionExecutable
```

## Tests

The tests of the module run in the browser (`jsBrowserTest`).
