package com.company.team.project.universal.plugin

import org.gradle.api.Project

/**
 * Coordinates shared by every module of the universal project.
 */
object UniversalCoordinates {

	/**
	 * Group used when `universal.group` is not declared in `gradle.properties`.
	 */
	const val defaultGroup: String = "com.company.team.project"

	/**
	 * Version used when `universal.version` is not declared in `gradle.properties`.
	 */
	const val defaultVersion: String = "0.0.1"

	/**
	 * Java version every Java and Kotlin compilation of the project targets.
	 */
	const val javaVersion: Int = 21

	/**
	 * Applies the coordinates of the project to the module.
	 */
	fun applyTo(project: Project) {
		project.group = project.providers.gradleProperty("universal.group").getOrElse(defaultGroup)
		project.version = project.providers.gradleProperty("universal.version").getOrElse(defaultVersion)
	}

}
