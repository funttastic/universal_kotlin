package com.company.team.project.library.multiple_sources.macos

import com.company.team.project.common.core.UniversalExampleNode
import com.company.team.project.common.core.formatOutput

/**
 * Node of the universal hierarchy contributed by the macos of the library multiple_sources module.
 *
 * It reuses the hierarchy of `com.company.team.project.library.multiple_sources.apple`, `com.company.team.project.common.single_source.macos`, `com.company.team.project.common.multiple_sources.macos`.
 */
object ExampleObject : UniversalExampleNode(
	exampleIdentifier = "com.company.team.project.library.multiple_sources.macos",
	parents = listOf(
		com.company.team.project.library.multiple_sources.apple.ExampleObject,
		com.company.team.project.common.single_source.macos.ExampleObject,
		com.company.team.project.common.multiple_sources.macos.ExampleObject,
	),
)

/**
 * Identifiers of the hierarchy reused by this node.
 */
fun exampleFunction(): Set<String> = ExampleObject.exampleIdentifiers()

/**
 * Message printed by the macos of the library multiple_sources module.
 */
val exampleValue: String = formatOutput(exampleFunction())
