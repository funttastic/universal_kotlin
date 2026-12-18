package com.company.team.project.universal.task

import com.company.team.project.universal.UniversalModule
import org.gradle.api.DefaultTask
import org.gradle.api.file.RegularFileProperty
import org.gradle.api.tasks.OutputFile
import org.gradle.api.tasks.TaskAction

/**
 * Writes the Graphviz definition of the module hierarchy of the universal project.
 */
abstract class UniversalArchitectureTask : DefaultTask() {

	/**
	 * File holding the Graphviz definition of the module hierarchy.
	 */
	@get:OutputFile
	abstract val definition: RegularFileProperty

	init {
		group = "documentation"
		description = "Writes the Graphviz definition of the module hierarchy of the universal project."
	}

	@TaskAction
	fun generate() {
		val definitionFile = definition.get().asFile

		definitionFile.parentFile.mkdirs()
		definitionFile.writeText(buildDefinition())
	}

	private fun buildDefinition(): String = buildString {
		appendLine("digraph universal {")
		appendLine("\trankdir = LR")
		appendLine("\tnode [shape = box, style = rounded, fontname = \"Helvetica\"]")
		appendLine()

		UniversalModule.entries.forEach { module ->
			val color = if (module.isLeaf) "\"#00C853\"" else "\"#90A4AE\""
			appendLine("\t\"${nodeIdentifier(module)}\" [label = \"${module.title}\", color = $color]")
		}

		appendLine()

		UniversalModule.entries.forEach { module ->
			val parent = module.parent ?: return@forEach

			appendLine("\t\"${nodeIdentifier(parent)}\" -> \"${nodeIdentifier(module)}\"")
		}

		appendLine("}")
	}

	private fun nodeIdentifier(module: UniversalModule): String = module.projectName.ifEmpty { "root" }
}
