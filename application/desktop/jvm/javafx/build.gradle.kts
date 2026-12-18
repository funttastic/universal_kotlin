import com.company.team.project.universal.UniversalModule
import com.company.team.project.universal.UniversalOperatingSystem

plugins {
	id("com.company.team.project.universal.kotlin-jvm")
}

universal {
	module = UniversalModule.applicationDesktopJvmJavafx
	description = "Universal Kotlin desktop application executed by the Java Virtual Machine with JavaFX."
	mainClass = "com.company.team.project.application.desktop.jvm.javafx.MainKt"
	dependsOn(
		UniversalModule.commonCore,
		UniversalModule.commonSingleSource,
		UniversalModule.commonMultipleSources,
		UniversalModule.librarySingleSource,
		UniversalModule.libraryMultipleSources,
	)
}

/**
 * Classifier of the JavaFX artifacts holding the native libraries of the host operating system.
 */
val javafxPlatform: String = when (UniversalOperatingSystem.current) {
	UniversalOperatingSystem.LINUX -> "linux"
	UniversalOperatingSystem.MACOS -> "mac"
	UniversalOperatingSystem.WINDOWS -> "win"
}

dependencies {
	listOf("javafx-base", "javafx-graphics", "javafx-controls").forEach { module ->
		implementation("org.openjfx:$module:${libs.versions.javafx.get()}:$javafxPlatform")
	}
}
