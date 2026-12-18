pluginManagement {
	includeBuild("build-logic")

	repositories {
		gradlePluginPortal()
		mavenCentral()
		google()
	}
}

dependencyResolutionManagement {
	repositories {
		mavenCentral()
		google()
	}
}

plugins {
	// Provisions the Java toolchains declared by the modules when the host has no matching JDK.
	id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

rootProject.name = "universal_kotlin"

/**
 * Every module of the universal hierarchy, in the order of the registry. The Gradle project name is
 * derived from the folder, so `common/single_source` is configured as `:common-single-source`.
 */
listOf(
	"common/core",
	"common/single_source",
	"common/multiple_sources",
	"library/single_source",
	"library/multiple_sources",
	"application/backend/jvm/spring_boot",
	"application/browser/js/vanilla",
	"application/browser/js/spa/react",
	"application/browser/webassembly/wasm_js",
	"application/desktop/jvm/javafx",
	"application/mobile/jvm/android",
	"application/mobile/native/apple/ios",
	"application/script/jvm/script",
	"application/television/native/apple/tvos",
	"application/terminal/jvm/terminal",
	"application/watch/native/apple/watchos",
).forEach { relativePath ->
	val projectName = relativePath.replace("/", "-").replace("_", "-")

	include(":$projectName")
	project(":$projectName").projectDir = file(relativePath)
}
