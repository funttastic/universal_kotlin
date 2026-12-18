plugins {
	alias(libs.plugins.kotlin.jvm)
	`java-gradle-plugin`
}

group = "com.company.team.project"
version = "0.0.1"

kotlin {
	jvmToolchain(21)
}

dependencies {
	implementation(project(":universal-core"))
	implementation(libs.kotlin.gradle.plugin)

	testImplementation(libs.kotlin.test)
}

val universalVersionsDirectory = layout.buildDirectory.dir("generated/universal")

val generateUniversalVersions = tasks.register("generateUniversalVersions") {
	val kotlinVersion = libs.versions.kotlin.get()
	val outputDirectory = universalVersionsDirectory

	inputs.property("kotlinVersion", kotlinVersion)
	outputs.dir(outputDirectory)

	doLast {
		val file = outputDirectory.get().file("com/company/team/project/universal/UniversalVersions.kt").asFile
		file.parentFile.mkdirs()
		file.writeText(
			"""
			|package com.company.team.project.universal
			|
			|/**
			| * Versions shared by the convention plugins, generated from `gradle/libs.versions.toml`.
			| */
			|object UniversalVersions {
			|
			|	const val kotlin: String = "$kotlinVersion"
			|}
			|
			""".trimMargin()
		)
	}
}

kotlin {
	sourceSets.named("main") {
		kotlin.srcDir(generateUniversalVersions)
	}
}

gradlePlugin {
	plugins {
		register("universalKotlinMultiplatform") {
			id = "com.company.team.project.universal.kotlin-multiplatform"
			implementationClass = "com.company.team.project.universal.plugin.UniversalKotlinMultiplatformPlugin"
		}

		register("universalKotlinJvm") {
			id = "com.company.team.project.universal.kotlin-jvm"
			implementationClass = "com.company.team.project.universal.plugin.UniversalKotlinJvmPlugin"
		}
	}
}

tasks.withType<Test>().configureEach {
	useJUnitPlatform()
}
