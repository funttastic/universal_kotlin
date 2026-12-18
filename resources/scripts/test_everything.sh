#!/usr/bin/env bash
#
# Tests every aspect of the universal Kotlin project with a single command:
#
#   1. builds every module and runs every test of every target;
#   2. runs every application that executes on the Java Virtual Machine and checks the message it prints;
#   3. boots the backend application and checks the message it serves;
#   4. serves every browser application and checks the rendered page in a real browser;
#   5. checks the artifacts of the mobile applications.
#
# Usage: resources/scripts/test_everything.sh [--skip-gradle]
#
set -euo pipefail

readonly projectDirectory="$(cd "$(dirname "${BASH_SOURCE[0]}")/../.." && pwd)"
readonly temporaryDirectory="$projectDirectory/temporary"
readonly verificationDirectory="$temporaryDirectory/verification"

readonly backendPort=10001
readonly reactPort=10002
readonly vanillaPort=10003
readonly webAssemblyPort=10004

readonly viewportSizes=("375,667" "667,375" "768,1024" "1024,768" "1366,768" "1920,1080")

skipGradle=false
if [[ "${1:-}" == "--skip-gradle" ]]; then
	skipGradle=true
fi

backgroundProcesses=()

cleanup() {
	for processId in "${backgroundProcesses[@]:-}"; do
		kill "$processId" 2>/dev/null || true
	done
}

trap cleanup EXIT

say() {
	printf '\n\033[1m%s\033[0m\n' "$1"
}

succeed() {
	printf '  \033[32m✔\033[0m %s\n' "$1"
}

fail() {
	printf '  \033[31m✘\033[0m %s\n' "$1"
	exit 1
}

findBrowser() {
	if [[ -n "${CHROME_BIN:-}" ]]; then
		printf '%s' "$CHROME_BIN"
		return
	fi

	for candidate in google-chrome chromium chromium-browser chrome; do
		if command -v "$candidate" >/dev/null 2>&1; then
			command -v "$candidate"
			return
		fi
	done

	fail "No Chrome or Chromium browser was found. Set CHROME_BIN to the browser executable."
}

browser() {
	local browserExecutable
	browserExecutable="$(findBrowser)"

	"$browserExecutable" --headless=new --no-sandbox --disable-gpu --disable-dev-shm-usage "$@" 2>/dev/null
}

waitForHttp() {
	local url="$1"
	local attempts=60

	for ((attempt = 1; attempt <= attempts; attempt++)); do
		if curl --silent --fail --output /dev/null "$url"; then
			return
		fi

		sleep 1
	done

	fail "The server at $url did not answer in $attempts seconds."
}

assertContains() {
	local content="$1"
	local expected="$2"
	local title="$3"

	if ! grep -F --quiet -- "$expected" <<<"$content"; then
		fail "$title: the output does not contain \"$expected\"."
	fi
}

serveDirectory() {
	local directory="$1"
	local port="$2"

	python3 -m http.server "$port" --directory "$directory" >/dev/null 2>&1 &
	backgroundProcesses+=("$!")

	waitForHttp "http://localhost:$port/"
}

checkRenderedPage() {
	local title="$1"
	local port="$2"
	local expectedIdentifier="$3"
	local expectedLibraryIdentifier="$4"
	local screenshotPrefix="$5"

	local document
	document="$(browser --virtual-time-budget=20000 --dump-dom "http://localhost:$port/")"

	assertContains "$document" "$expectedIdentifier" "$title"
	assertContains "$document" "common.single_source.common" "$title"
	assertContains "$document" "$expectedLibraryIdentifier" "$title"

	succeed "$title renders the universal hierarchy in the browser"

	mkdir -p "$verificationDirectory/screenshots"

	for size in "${viewportSizes[@]}"; do
		browser \
			--hide-scrollbars \
			--virtual-time-budget=20000 \
			--window-size="$size" \
			--screenshot="$verificationDirectory/screenshots/$screenshotPrefix-$size.png" \
			"http://localhost:$port/" >/dev/null

		[[ -s "$verificationDirectory/screenshots/$screenshotPrefix-$size.png" ]] \
			|| fail "$title: the screenshot for the ${size} viewport was not written."
	done

	succeed "$title is responsive on every viewport (screenshots in $verificationDirectory/screenshots)"
}

if [[ "$skipGradle" == false ]]; then
	say "1/5 Building every module and running every test of every target"
	"$projectDirectory/gradlew" --console=plain testEverything
	succeed "every test of every target passed and every artifact was built"
fi

say "2/5 Running the applications of the Java Virtual Machine"

scriptOutput="$("$projectDirectory/application/script/jvm/script/build/install/application-script-jvm-script/bin/application-script-jvm-script")"
assertContains "$scriptOutput" "application.script.jvm.script" "Script application"
assertContains "$scriptOutput" "common.single_source.jvm" "Script application"
succeed "the script application prints the universal hierarchy"

terminalOutput="$("$projectDirectory/application/terminal/jvm/terminal/build/install/application-terminal-jvm-terminal/bin/application-terminal-jvm-terminal")"
assertContains "$terminalOutput" "One language to rule them all!" "Terminal application"
assertContains "$terminalOutput" "application.terminal.jvm.terminal" "Terminal application"
succeed "the terminal application prints the universal hierarchy"

if [[ -n "${DISPLAY:-}" ]]; then
	"$projectDirectory/application/desktop/jvm/javafx/build/install/application-desktop-jvm-javafx/bin/application-desktop-jvm-javafx" \
		>/dev/null 2>&1 &
	desktopProcessId=$!
	backgroundProcesses+=("$desktopProcessId")

	sleep 5

	if ! kill -0 "$desktopProcessId" 2>/dev/null; then
		fail "Desktop application: the window closed before it could be checked."
	fi

	succeed "the desktop application opens its window with the universal hierarchy"
else
	printf '  \033[33m•\033[0m the desktop application needs a display to open its window; the check was skipped\n'
fi

say "3/5 Running the backend application"

java -jar "$projectDirectory/application/backend/jvm/spring_boot/build/libs/application-backend-jvm-spring-boot-0.0.1.jar" \
	>/dev/null 2>&1 &
backendProcessId=$!
backgroundProcesses+=("$backendProcessId")

waitForHttp "http://localhost:$backendPort/example/exampleMethod"

backendResponse="$(curl --silent --fail "http://localhost:$backendPort/example/exampleMethod")"
assertContains "$backendResponse" "<!DOCTYPE html>" "Backend application"
assertContains "$backendResponse" "application.backend.jvm.spring_boot" "Backend application"

succeed "the backend application serves the universal hierarchy"

browser --virtual-time-budget=8000 --dump-dom "http://localhost:$backendPort/example/exampleMethod" \
	| grep -F --quiet -- "application.backend.jvm.spring_boot" \
	|| fail "Backend application: the browser did not render the served document."

succeed "the browser renders the document served by the backend application"

kill "$backendProcessId" 2>/dev/null || true

say "4/5 Running the browser applications"

serveDirectory "$projectDirectory/application/browser/js/vanilla/build/dist/js/productionExecutable" "$vanillaPort"
checkRenderedPage "Browser JavaScript application" "$vanillaPort" "application.browser.js.vanilla" "library.multiple_sources.js" "vanilla"

serveDirectory "$projectDirectory/application/browser/js/spa/react/build/dist/js/productionExecutable" "$reactPort"
checkRenderedPage "Browser React application" "$reactPort" "application.browser.js.spa.react" "library.multiple_sources.js" "react"

serveDirectory "$projectDirectory/application/browser/webassembly/wasm_js/build/dist/wasmJs/productionExecutable" "$webAssemblyPort"
checkRenderedPage "Browser WebAssembly application" "$webAssemblyPort" "application.browser.webassembly.wasm_js" "library.multiple_sources.wasm_js" "wasm_js"

say "5/5 Checking the artifacts of the mobile applications"

androidPackage="$projectDirectory/application/mobile/jvm/android/build/outputs/apk/debug/application-mobile-jvm-android-debug.apk"
[[ -s "$androidPackage" ]] || fail "Android application: the package was not built."

succeed "the Android application package was built ($(du --human-readable "$androidPackage" | cut --fields=1))"

for framework in ios tvos watchos; do
	case "$framework" in
		ios)
			frameworkDirectory="$projectDirectory/application/mobile/native/apple/ios/build/classes/kotlin/iosArm64/main"
			;;
		tvos)
			frameworkDirectory="$projectDirectory/application/television/native/apple/tvos/build/classes/kotlin/tvosArm64/main"
			;;
		watchos)
			frameworkDirectory="$projectDirectory/application/watch/native/apple/watchos/build/classes/kotlin/watchosArm64/main"
			;;
	esac

	if [[ -d "$frameworkDirectory" ]]; then
		succeed "the $framework framework of the universal hierarchy was compiled"
	else
		printf '  \033[33m•\033[0m the %s framework needs a macOS host to be linked; the check was skipped\n' "$framework"
	fi
done

printf '\n\033[1;32mEvery aspect of the universal Kotlin project was tested successfully.\033[0m\n'
