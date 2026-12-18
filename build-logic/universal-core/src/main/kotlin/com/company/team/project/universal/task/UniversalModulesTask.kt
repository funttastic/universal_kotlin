package com.company.team.project.universal.task

import com.company.team.project.universal.UniversalModule
import org.gradle.api.DefaultTask
import org.gradle.api.tasks.TaskAction

/**
 * Prints the module hierarchy of the universal project.
 */
abstract class UniversalModulesTask : DefaultTask() {

	init {
		group = "help"
		description = "Prints the module hierarchy of the universal project."
	}

	@TaskAction
	fun report() {
		val modules = UniversalModule.entries

		val title = "Modules of the universal Kotlin project"
		println(title)
		println("=".repeat(title.length))

		modules.forEach { module ->
			val depth = module.ancestors.size
			val indentation = "  ".repeat(depth)
			val kind = if (module.isLeaf) "module" else "grouping"

			println("$indentation${module.projectName.ifEmpty { "(root)" }} — ${module.title} ($kind)")
		}
	}
}
