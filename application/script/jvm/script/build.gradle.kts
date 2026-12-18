import com.company.team.project.universal.UniversalModule

plugins {
	id("com.company.team.project.universal.kotlin-jvm")
}

universal {
	module = UniversalModule.applicationScriptJvmScript
	description = "Universal Kotlin script application executed by the Java Virtual Machine."
	mainClass = "com.company.team.project.application.script.jvm.script.MainKt"
	dependsOn(
		UniversalModule.commonCore,
		UniversalModule.commonSingleSource,
		UniversalModule.commonMultipleSources,
		UniversalModule.librarySingleSource,
		UniversalModule.libraryMultipleSources,
	)
}
