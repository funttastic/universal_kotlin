# Universal Kotlin

## Application -> Browser -> JavaScript -> SPA -> React

Module with a single page browser application written in JavaScript with React. The root component renders the
hierarchy reused by the module with the same markup and style sheet used by every browser output of the project.

## Building and testing

```bash
./gradlew :application-browser-js-spa-react:universalVerify
```

## Running

```bash
./gradlew :application-browser-js-spa-react:jsBrowserDevelopmentRun

# or serve the distribution
./gradlew :application-browser-js-spa-react:jsBrowserDistribution
python3 -m http.server 10002 --directory application/browser/js/spa/react/build/dist/js/productionExecutable
```

## Tests

The tests of the module run in the browser (`jsBrowserTest`).
