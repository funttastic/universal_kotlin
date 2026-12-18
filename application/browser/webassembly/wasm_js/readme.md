# Universal Kotlin

## Application -> Browser -> WebAssembly -> Wasm Js

Module with a browser application compiled to WebAssembly. It renders the hierarchy reused by the module inside the
`target` element of the page.

## Building and testing

```bash
./gradlew :application-browser-webassembly-wasm-js:universalVerify
```

## Running

```bash
./gradlew :application-browser-webassembly-wasm-js:wasmJsBrowserDevelopmentRun

# or serve the distribution (the server must serve `.wasm` files as `application/wasm`)
./gradlew :application-browser-webassembly-wasm-js:wasmJsBrowserDistribution
python3 -m http.server 10004 --directory application/browser/webassembly/wasm_js/build/dist/wasmJs/productionExecutable
```

## Tests

The tests of the module run in the browser (`wasmJsBrowserTest`).
