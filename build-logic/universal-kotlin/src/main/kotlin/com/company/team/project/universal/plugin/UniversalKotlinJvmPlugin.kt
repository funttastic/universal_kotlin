package com.company.team.project.universal.plugin

import com.company.team.project.universal.UniversalExtension
import com.company.team.project.universal.UniversalVersions
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.plugins.JavaApplication
import org.gradle.api.tasks.testing.Test
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmProjectExtension

/**
 * Convention plugin of the JVM applications of the universal project.
 *
 * It applies the Kotlin JVM and the application plugins and configures coordinates, toolchain,
 * entry point and tests from the `universal` block.
 */
class UniversalKotlinJvmPlugin : Plugin<Project> {

	override fun apply(project: Project) {
		project.pluginManager.apply(UniversalProjectPlugin::class.java)
		project.pluginManager.apply("org.jetbrains.kotlin.jvm")
		project.pluginManager.apply("application")

		val extension = UniversalExtension { }

		project.extensions.add(
			UniversalExtension::class.java,
			"universal",
			extension,
		)

		project.afterEvaluate {
			UniversalJvmConfigurer(project, extension).configure()
		}
	}
}

/**
 * Configures a JVM application module following the conventions of the universal project.
 */
internal class UniversalJvmConfigurer(
	private val project: Project,
	private val extension: UniversalExtension,
) {

	private val module = extension.resolvedModule

	private val kotlin = project.extensions.getByType(KotlinJvmProjectExtension::class.java)

	fun configure() {
		UniversalCoordinates.applyTo(project)

		kotlin.jvmToolchain(UniversalCoordinates.javaVersion)

		project.extensions.configure(JavaApplication::class.java) { application ->
			application.mainClass.set(
				extension.mainClass ?: throw IllegalStateException(
					"The entry point of the JVM universal application \"${module.projectName}\" must be declared, " +
						"for instance: universal { mainClass = \"com.company.team.project.ExampleKt\" }."
				)
			)
		}

		extension.dependencies.forEach { module ->
			project.dependencies.add("implementation", project.dependencies.project(mapOf("path" to module.projectPath)))
		}

		project.dependencies.add(
			"testImplementation",
			"org.jetbrains.kotlin:kotlin-test-junit5:${UniversalVersions.kotlin}",
		)

		project.tasks.withType(Test::class.java).configureEach { test ->
			test.useJUnitPlatform()
		}

		project.tasks.register("universalVerify") { task ->
			task.group = "verification"
			task.description = "Verifies the universal module ${module.projectName}: its tests and its distribution."

			task.dependsOn("test")
			task.dependsOn("assemble")
			task.dependsOn("installDist")
		}
	}
}
