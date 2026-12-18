package com.company.team.project.library.single_source.macos

import com.company.team.project.common.core.UniversalExampleNode
import com.company.team.project.common.core.formatOutput

/**
 * Node of the universal hierarchy contributed by the macos of the library single_source module.
 *
 * It reuses the hierarchy of `com.company.team.project.library.single_source.apple`, `com.company.team.project.common.single_source.macos`, `com.company.team.project.common.multiple_sources.macos`.
 */
object ExampleObject : UniversalExampleNode(
	exampleIdentifier = "com.company.team.project.library.single_source.macos",
	parents = listOf(
		com.company.team.project.library.single_source.apple.ExampleObject,
		com.company.team.project.common.single_source.macos.ExampleObject,
		com.company.team.project.common.multiple_sources.macos.ExampleObject,
	),
)

/**
 * Identifiers of the hierarchy reused by this node.
 */
fun exampleFunction(): Set<String> = ExampleObject.exampleIdentifiers()

/**
 * Message printed by the macos of the library single_source module.
 */
val exampleValue: String = formatOutput(exampleFunction())
