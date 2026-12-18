import com.company.team.project.universal.UniversalModule

plugins {
	id("com.company.team.project.universal.kotlin-jvm")
}

universal {
	module = UniversalModule.applicationTerminalJvmTerminal
	description = "Universal Kotlin terminal application executed by the Java Virtual Machine."
	mainClass = "com.company.team.project.application.terminal.jvm.terminal.MainKt"
	dependsOn(
		UniversalModule.commonCore,
		UniversalModule.commonSingleSource,
		UniversalModule.commonMultipleSources,
		UniversalModule.librarySingleSource,
		UniversalModule.libraryMultipleSources,
	)
}

dependencies {
	implementation(libs.jline.terminal)
}
