package com.company.team.project.library.multiple_sources.jvm

import com.company.team.project.common.core.UniversalExampleNode
import com.company.team.project.common.core.formatOutput

/**
 * Node of the universal hierarchy contributed by the jvm of the library multiple_sources module.
 *
 * It reuses the hierarchy of `com.company.team.project.library.multiple_sources.common`, `com.company.team.project.common.single_source.jvm`, `com.company.team.project.common.multiple_sources.jvm`.
 */
object ExampleObject : UniversalExampleNode(
	exampleIdentifier = "com.company.team.project.library.multiple_sources.jvm",
	parents = listOf(
		com.company.team.project.library.multiple_sources.common.ExampleObject,
		com.company.team.project.common.single_source.jvm.ExampleObject,
		com.company.team.project.common.multiple_sources.jvm.ExampleObject,
	),
)

/**
 * Identifiers of the hierarchy reused by this node.
 */
fun exampleFunction(): Set<String> = ExampleObject.exampleIdentifiers()

/**
 * Message printed by the jvm of the library multiple_sources module.
 */
val exampleValue: String = formatOutput(exampleFunction())
