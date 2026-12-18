package com.company.team.project.library.multiple_sources.apple

import com.company.team.project.common.core.UniversalExampleNode
import com.company.team.project.common.core.formatOutput

/**
 * Node of the universal hierarchy contributed by the apple of the library multiple_sources module.
 *
 * It reuses the hierarchy of `com.company.team.project.library.multiple_sources.native`, `com.company.team.project.common.single_source.apple`, `com.company.team.project.common.multiple_sources.apple`.
 */
object ExampleObject : UniversalExampleNode(
	exampleIdentifier = "com.company.team.project.library.multiple_sources.apple",
	parents = listOf(
		com.company.team.project.library.multiple_sources.native.ExampleObject,
		com.company.team.project.common.single_source.apple.ExampleObject,
		com.company.team.project.common.multiple_sources.apple.ExampleObject,
	),
)

/**
 * Identifiers of the hierarchy reused by this node.
 */
fun exampleFunction(): Set<String> = ExampleObject.exampleIdentifiers()

/**
 * Message printed by the apple of the library multiple_sources module.
 */
val exampleValue: String = formatOutput(exampleFunction())
