package com.company.team.project.universal

/**
 * Registry of every module of the universal Kotlin project.
 *
 * The registry is the single source of truth for the module taxonomy: each entry knows its parent
 * and its folder, and every other property (project name, Gradle path, title, description, Maven
 * coordinates) is derived from it. Groupings without a `build.gradle.kts` are part of the taxonomy
 * as well, so the hierarchy stays documented and verifiable.
 */
enum class UniversalModule(
	val relativePath: String,
	val parent: UniversalModule? = null,
) {
	root(relativePath = ""),

	common(relativePath = "common", parent = root),
	commonCore(relativePath = "common/core", parent = common),
	commonSingleSource(relativePath = "common/single_source", parent = common),
	commonMultipleSources(relativePath = "common/multiple_sources", parent = common),

	library(relativePath = "library", parent = root),
	librarySingleSource(relativePath = "library/single_source", parent = library),
	libraryMultipleSources(relativePath = "library/multiple_sources", parent = library),

	application(relativePath = "application", parent = root),

	applicationBackend(relativePath = "application/backend", parent = application),
	applicationBackendJvm(relativePath = "application/backend/jvm", parent = applicationBackend),
	applicationBackendJvmSpringBoot(
		relativePath = "application/backend/jvm/spring_boot",
		parent = applicationBackendJvm,
	),

	applicationBrowser(relativePath = "application/browser", parent = application),
	applicationBrowserJs(relativePath = "application/browser/js", parent = applicationBrowser),
	applicationBrowserJsVanilla(
		relativePath = "application/browser/js/vanilla",
		parent = applicationBrowserJs,
	),
	applicationBrowserJsSpa(relativePath = "application/browser/js/spa", parent = applicationBrowserJs),
	applicationBrowserJsSpaReact(
		relativePath = "application/browser/js/spa/react",
		parent = applicationBrowserJsSpa,
	),
	applicationBrowserWebassembly(
		relativePath = "application/browser/webassembly",
		parent = applicationBrowser,
	),
	applicationBrowserWebassemblyWasmJs(
		relativePath = "application/browser/webassembly/wasm_js",
		parent = applicationBrowserWebassembly,
	),

	applicationDesktop(relativePath = "application/desktop", parent = application),
	applicationDesktopJvm(relativePath = "application/desktop/jvm", parent = applicationDesktop),
	applicationDesktopJvmJavafx(
		relativePath = "application/desktop/jvm/javafx",
		parent = applicationDesktopJvm,
	),

	applicationMobile(relativePath = "application/mobile", parent = application),
	applicationMobileJvm(relativePath = "application/mobile/jvm", parent = applicationMobile),
	applicationMobileJvmAndroid(
		relativePath = "application/mobile/jvm/android",
		parent = applicationMobileJvm,
	),
	applicationMobileNative(relativePath = "application/mobile/native", parent = applicationMobile),
	applicationMobileNativeApple(
		relativePath = "application/mobile/native/apple",
		parent = applicationMobileNative,
	),
	applicationMobileNativeAppleIos(
		relativePath = "application/mobile/native/apple/ios",
		parent = applicationMobileNativeApple,
	),

	applicationScript(relativePath = "application/script", parent = application),
	applicationScriptJvm(relativePath = "application/script/jvm", parent = applicationScript),
	applicationScriptJvmScript(
		relativePath = "application/script/jvm/script",
		parent = applicationScriptJvm,
	),

	applicationTelevision(relativePath = "application/television", parent = application),
	applicationTelevisionNative(
		relativePath = "application/television/native",
		parent = applicationTelevision,
	),
	applicationTelevisionNativeApple(
		relativePath = "application/television/native/apple",
		parent = applicationTelevisionNative,
	),
	applicationTelevisionNativeAppleTvos(
		relativePath = "application/television/native/apple/tvos",
		parent = applicationTelevisionNativeApple,
	),

	applicationTerminal(relativePath = "application/terminal", parent = application),
	applicationTerminalJvm(relativePath = "application/terminal/jvm", parent = applicationTerminal),
	applicationTerminalJvmTerminal(
		relativePath = "application/terminal/jvm/terminal",
		parent = applicationTerminalJvm,
	),

	applicationWatch(relativePath = "application/watch", parent = application),
	applicationWatchNative(relativePath = "application/watch/native", parent = applicationWatch),
	applicationWatchNativeApple(
		relativePath = "application/watch/native/apple",
		parent = applicationWatchNative,
	),
	applicationWatchNativeAppleWatchos(
		relativePath = "application/watch/native/apple/watchos",
		parent = applicationWatchNativeApple,
	),
	;

	/**
	 * Name of the Gradle project, derived from the folder hierarchy.
	 */
	val projectName: String by lazy {
		relativePath.replace("/", "-").replace("_", "-")
	}

	/**
	 * Path of the Gradle project, prefixed with the separator used by Gradle.
	 */
	val projectPath: String by lazy {
		":$projectName"
	}

	/**
	 * Name of the folder holding the module.
	 */
	val directoryName: String by lazy {
		relativePath.substringAfterLast("/")
	}

	/**
	 * Package segment used by the sources of the module, derived from the folder hierarchy.
	 */
	val packageSegment: String by lazy {
		relativePath.replace("/", ".")
	}

	/**
	 * Human readable title, derived from the folder hierarchy.
	 */
	val title: String by lazy {
		if (relativePath.isEmpty()) {
			"Universal Kotlin"
		} else {
			relativePath.split("/").joinToString(" → ") { segment ->
				segment.split("_").joinToString(" ") { word ->
					word.replaceFirstChar { character -> character.uppercase() }
				}
			}
		}
	}

	/**
	 * Human readable description of the module.
	 */
	val description: String by lazy {
		"$title module of the universal Kotlin project."
	}

	/**
	 * Children of the module, in declaration order.
	 */
	val children: List<UniversalModule> by lazy {
		entries.filter { it.parent == this }
	}

	/**
	 * Ancestors of the module, from the closest parent up to the root.
	 */
	val ancestors: List<UniversalModule> by lazy {
		generateSequence(parent) { it.parent }.toList()
	}

	/**
	 * Tells whether the module has no children, which means it is a Gradle module with sources.
	 */
	val isLeaf: Boolean
		get() = children.isEmpty()

	override fun toString(): String = title

	companion object {

		/**
		 * Every module that declares a `build.gradle.kts`, in declaration order.
		 */
		val leaves: List<UniversalModule> by lazy {
			entries.filter { it.isLeaf }
		}

		/**
		 * Looks a module up by its Gradle project name.
		 */
		fun getByProjectName(projectName: String): UniversalModule? =
			entries.firstOrNull { it.projectName == projectName }

		/**
		 * Looks a module up by its folder, relative to the root of the project.
		 */
		fun getByRelativePath(relativePath: String): UniversalModule? =
			entries.firstOrNull { it.relativePath == relativePath.replace('\\', '/').trim('/') }
	}
}
