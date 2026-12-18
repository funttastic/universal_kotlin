package com.company.team.project.universal

/**
 * Family a [UniversalPlatform] belongs to. It mirrors the intermediate source sets the Kotlin
 * Multiplatform default hierarchy template creates, so the universal source hierarchy reuses the
 * same grouping.
 */
enum class UniversalPlatformFamily(
	val id: String,
	val title: String,
) {
	ANDROID("android", "Android"),
	APPLE("apple", "Apple"),
	JVM("jvm", "JVM"),
	NATIVE("native", "Native"),
	WEB("web", "Web"),
	;

	override fun toString(): String = title
}

/**
 * A platform a universal module can be compiled to.
 *
 * @property targetName name of the target in the Kotlin Multiplatform DSL.
 * @property id snake case identifier used by the single source folder layout and by the package names.
 */
enum class UniversalPlatform(
	val targetName: String,
	val id: String,
	val title: String,
	val description: String,
	val family: UniversalPlatformFamily,
	val supportedHosts: Set<UniversalOperatingSystem>,
) {
	JVM(
		targetName = "jvm",
		id = "jvm",
		title = "JVM",
		description = "Runs on the Java Virtual Machine.",
		family = UniversalPlatformFamily.JVM,
		supportedHosts = UniversalOperatingSystem.all,
	),
	JS(
		targetName = "js",
		id = "js",
		title = "JavaScript",
		description = "Compiles to JavaScript for browsers and Node.js.",
		family = UniversalPlatformFamily.WEB,
		supportedHosts = UniversalOperatingSystem.all,
	),
	WASM_JS(
		targetName = "wasmJs",
		id = "wasm_js",
		title = "WebAssembly",
		description = "Compiles to WebAssembly for browsers and Node.js.",
		family = UniversalPlatformFamily.WEB,
		supportedHosts = UniversalOperatingSystem.all,
	),
	ANDROID(
		targetName = "android",
		id = "android",
		title = "Android",
		description = "Runs on Android devices.",
		family = UniversalPlatformFamily.ANDROID,
		supportedHosts = UniversalOperatingSystem.all,
	),
	LINUX_X64(
		targetName = "linuxX64",
		id = "linux_x64",
		title = "Linux x64",
		description = "Runs natively on Linux x64.",
		family = UniversalPlatformFamily.NATIVE,
		supportedHosts = UniversalOperatingSystem.unix,
	),
	LINUX_ARM64(
		targetName = "linuxArm64",
		id = "linux_arm64",
		title = "Linux ARM64",
		description = "Runs natively on Linux ARM64.",
		family = UniversalPlatformFamily.NATIVE,
		supportedHosts = UniversalOperatingSystem.unix,
	),
	MACOS_ARM64(
		targetName = "macosArm64",
		id = "macos_arm64",
		title = "macOS ARM64",
		description = "Runs natively on macOS ARM64.",
		family = UniversalPlatformFamily.APPLE,
		supportedHosts = setOf(UniversalOperatingSystem.MACOS),
	),
	IOS_X64(
		targetName = "iosX64",
		id = "ios_x64",
		title = "iOS x64",
		description = "Runs on the iOS simulator for x64 hosts.",
		family = UniversalPlatformFamily.APPLE,
		supportedHosts = setOf(UniversalOperatingSystem.MACOS),
	),
	IOS_ARM64(
		targetName = "iosArm64",
		id = "ios_arm64",
		title = "iOS ARM64",
		description = "Runs on iOS devices.",
		family = UniversalPlatformFamily.APPLE,
		supportedHosts = setOf(UniversalOperatingSystem.MACOS),
	),
	IOS_SIMULATOR_ARM64(
		targetName = "iosSimulatorArm64",
		id = "ios_simulator_arm64",
		title = "iOS simulator ARM64",
		description = "Runs on the iOS simulator for ARM64 hosts.",
		family = UniversalPlatformFamily.APPLE,
		supportedHosts = setOf(UniversalOperatingSystem.MACOS),
	),
	TVOS_ARM64(
		targetName = "tvosArm64",
		id = "tvos_arm64",
		title = "tvOS ARM64",
		description = "Runs on Apple TV devices.",
		family = UniversalPlatformFamily.APPLE,
		supportedHosts = setOf(UniversalOperatingSystem.MACOS),
	),
	TVOS_SIMULATOR_ARM64(
		targetName = "tvosSimulatorArm64",
		id = "tvos_simulator_arm64",
		title = "tvOS simulator ARM64",
		description = "Runs on the tvOS simulator for ARM64 hosts.",
		family = UniversalPlatformFamily.APPLE,
		supportedHosts = setOf(UniversalOperatingSystem.MACOS),
	),
	WATCHOS_ARM64(
		targetName = "watchosArm64",
		id = "watchos_arm64",
		title = "watchOS ARM64",
		description = "Runs on Apple Watch devices.",
		family = UniversalPlatformFamily.APPLE,
		supportedHosts = setOf(UniversalOperatingSystem.MACOS),
	),
	WATCHOS_SIMULATOR_ARM64(
		targetName = "watchosSimulatorArm64",
		id = "watchos_simulator_arm64",
		title = "watchOS simulator ARM64",
		description = "Runs on the watchOS simulator for ARM64 hosts.",
		family = UniversalPlatformFamily.APPLE,
		supportedHosts = setOf(UniversalOperatingSystem.MACOS),
	),
	MINGW_X64(
		targetName = "mingwX64",
		id = "mingw_x64",
		title = "MinGW x64",
		description = "Runs natively on Windows x64.",
		family = UniversalPlatformFamily.NATIVE,
		supportedHosts = setOf(UniversalOperatingSystem.WINDOWS),
	),
	;

	/**
	 * Tells whether the current host operating system can compile this platform.
	 */
	val isSupportedByCurrentHost: Boolean
		get() = UniversalOperatingSystem.current in supportedHosts

	override fun toString(): String = title

	companion object {

		/**
		 * Platforms every universal library supports.
		 */
		val library: List<UniversalPlatform> = listOf(
			JVM,
			JS,
			WASM_JS,
			LINUX_X64,
			LINUX_ARM64,
			MACOS_ARM64,
			IOS_X64,
			IOS_ARM64,
			IOS_SIMULATOR_ARM64,
			MINGW_X64,
		)

		/**
		 * Platforms the universal core supports: every library platform plus the television and watch
		 * platforms.
		 */
		val core: List<UniversalPlatform> = library + listOf(
			TVOS_ARM64,
			TVOS_SIMULATOR_ARM64,
			WATCHOS_ARM64,
			WATCHOS_SIMULATOR_ARM64,
		)

		/**
		 * Platforms every browser application supports.
		 */
		val browser: List<UniversalPlatform> = listOf(JS, WASM_JS)

		/**
		 * Platforms every Apple framework supports.
		 */
		val ios: List<UniversalPlatform> = listOf(IOS_ARM64, IOS_SIMULATOR_ARM64, IOS_X64)

		/**
		 * Platforms every television framework supports.
		 */
		val tvos: List<UniversalPlatform> = listOf(TVOS_ARM64, TVOS_SIMULATOR_ARM64)

		/**
		 * Platforms every watch framework supports.
		 */
		val watchos: List<UniversalPlatform> = listOf(WATCHOS_ARM64, WATCHOS_SIMULATOR_ARM64)

		/**
		 * Looks a platform up by its Kotlin Multiplatform target name.
		 */
		fun getByTargetName(targetName: String): UniversalPlatform? =
			entries.firstOrNull { it.targetName == targetName }
	}
}