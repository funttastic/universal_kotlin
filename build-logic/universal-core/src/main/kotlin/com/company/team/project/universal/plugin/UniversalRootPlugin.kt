package com.company.team.project.universal.plugin

import com.company.team.project.universal.UniversalModule
import com.company.team.project.universal.task.UniversalArchitectureTask
import com.company.team.project.universal.task.UniversalModulesTask
import org.gradle.api.Plugin
import org.gradle.api.Project

/**
 * Convention plugin of the root project of the universal hierarchy.
 *
 * It registers the tasks that report the module hierarchy and the task that verifies every module of
 * the project.
 */
class UniversalRootPlugin : Plugin<Project> {

	override fun apply(project: Project) {
		project.pluginManager.apply("base")

		project.tasks.register("universalModules", UniversalModulesTask::class.java)

		project.tasks.register("universalArchitecture", UniversalArchitectureTask::class.java) { task ->
			task.definition.set(
				project.layout.projectDirectory.file("resources/architecture/diagram/modules.dot")
			)
		}

		project.tasks.register("testEverything") { task ->
			task.group = "verification"
			task.description = "Tests every aspect of every module: every test of every target and every artifact."

			task.dependsOn(UniversalModule.leaves.map { module -> "${module.projectPath}:universalVerify" })
			task.dependsOn(project.gradle.includedBuild("build-logic").task(":universal-core:test"))
		}
	}
}
