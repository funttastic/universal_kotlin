package com.company.team.project.universal.plugin

import com.company.team.project.universal.UniversalExtension
import org.gradle.api.Plugin
import org.gradle.api.Project

/**
 * Convention plugin of every multiplatform module of the universal project.
 *
 * It applies the Kotlin Multiplatform plugin and configures the module from the `universal` block as
 * the block declares the platforms, the modules and the source sets of the module.
 */
class UniversalKotlinMultiplatformPlugin : Plugin<Project> {

	override fun apply(project: Project) {
		project.pluginManager.apply(UniversalProjectPlugin::class.java)
		project.pluginManager.apply("org.jetbrains.kotlin.multiplatform")

		var configurer: UniversalMultiplatformConfigurer? = null

		val extension = UniversalExtension { configurer?.configure() }

		project.extensions.add(
			UniversalExtension::class.java,
			"universal",
			extension,
		)

		configurer = UniversalMultiplatformConfigurer(project, extension)
	}
}
