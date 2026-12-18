package com.company.team.project.universal.plugin

import org.gradle.api.Plugin
import org.gradle.api.Project

/**
 * Convention plugin that gives a module the coordinates of the universal project.
 *
 * Modules configured by a third party plugin, such as the Android Gradle plugin, apply this plugin
 * beside the third party plugin.
 */
class UniversalProjectPlugin : Plugin<Project> {

	override fun apply(project: Project) {
		UniversalCoordinates.applyTo(project)
	}
}
