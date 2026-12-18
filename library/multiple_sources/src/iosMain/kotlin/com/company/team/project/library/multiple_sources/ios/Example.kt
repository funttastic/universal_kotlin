package com.company.team.project.library.multiple_sources.ios

import com.company.team.project.common.core.UniversalExampleNode
import com.company.team.project.common.core.formatOutput

/**
 * Node of the universal hierarchy contributed by the ios of the library multiple_sources module.
 *
 * It reuses the hierarchy of `com.company.team.project.library.multiple_sources.apple`, `com.company.team.project.common.single_source.ios`, `com.company.team.project.common.multiple_sources.ios`.
 */
object ExampleObject : UniversalExampleNode(
	exampleIdentifier = "com.company.team.project.library.multiple_sources.ios",
	parents = listOf(
		com.company.team.project.library.multiple_sources.apple.ExampleObject,
		com.company.team.project.common.single_source.ios.ExampleObject,
		com.company.team.project.common.multiple_sources.ios.ExampleObject,
	),
)

/**
 * Identifiers of the hierarchy reused by this node.
 */
fun exampleFunction(): Set<String> = ExampleObject.exampleIdentifiers()

/**
 * Message printed by the ios of the library multiple_sources module.
 */
val exampleValue: String = formatOutput(exampleFunction())
