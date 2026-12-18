package com.company.team.project.library.multiple_sources.linux

import com.company.team.project.common.core.UniversalExampleNode
import com.company.team.project.common.core.formatOutput

/**
 * Node of the universal hierarchy contributed by the linux of the library multiple_sources module.
 *
 * It reuses the hierarchy of `com.company.team.project.library.multiple_sources.native`, `com.company.team.project.common.single_source.linux`, `com.company.team.project.common.multiple_sources.linux`.
 */
object ExampleObject : UniversalExampleNode(
	exampleIdentifier = "com.company.team.project.library.multiple_sources.linux",
	parents = listOf(
		com.company.team.project.library.multiple_sources.native.ExampleObject,
		com.company.team.project.common.single_source.linux.ExampleObject,
		com.company.team.project.common.multiple_sources.linux.ExampleObject,
	),
)

/**
 * Identifiers of the hierarchy reused by this node.
 */
fun exampleFunction(): Set<String> = ExampleObject.exampleIdentifiers()

/**
 * Message printed by the linux of the library multiple_sources module.
 */
val exampleValue: String = formatOutput(exampleFunction())
