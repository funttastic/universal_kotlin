package com.company.team.project.common.single_source.macos

import com.company.team.project.common.core.UniversalExampleNode
import com.company.team.project.common.core.formatOutput

/**
 * Node of the universal hierarchy contributed by the macos of the common single_source module.
 *
 * It reuses the hierarchy of `com.company.team.project.common.single_source.apple`.
 */
object ExampleObject : UniversalExampleNode(
	exampleIdentifier = "com.company.team.project.common.single_source.macos",
	parents = listOf(
		com.company.team.project.common.single_source.apple.ExampleObject,
	),
)

/**
 * Identifiers of the hierarchy reused by this node.
 */
fun exampleFunction(): Set<String> = ExampleObject.exampleIdentifiers()

/**
 * Message printed by the macos of the common single_source module.
 */
val exampleValue: String = formatOutput(exampleFunction())
