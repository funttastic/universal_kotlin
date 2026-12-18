import com.company.team.project.universal.UniversalModule

plugins {
	id("com.company.team.project.universal.kotlin-jvm")
	alias(libs.plugins.kotlin.spring)
	alias(libs.plugins.spring.boot)
}

universal {
	module = UniversalModule.applicationBackendJvmSpringBoot
	description = "Universal Kotlin backend application executed by the Java Virtual Machine with Spring Boot."
	mainClass = "com.company.team.project.application.backend.jvm.spring_boot.ApplicationKt"
	dependsOn(
		UniversalModule.commonCore,
		UniversalModule.commonSingleSource,
		UniversalModule.commonMultipleSources,
		UniversalModule.librarySingleSource,
		UniversalModule.libraryMultipleSources,
	)
}

dependencies {
	implementation(platform(libs.spring.boot.bom))
	implementation(libs.spring.boot.starter.web)
	testImplementation(libs.spring.boot.starter.test)
}
