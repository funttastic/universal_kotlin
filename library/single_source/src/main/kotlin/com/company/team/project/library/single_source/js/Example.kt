package com.company.team.project.library.single_source.js

import com.company.team.project.common.core.UniversalExampleNode
import com.company.team.project.common.core.formatOutput

/**
 * Node of the universal hierarchy contributed by the js of the library single_source module.
 *
 * It reuses the hierarchy of `com.company.team.project.library.single_source.common`, `com.company.team.project.common.single_source.js`, `com.company.team.project.common.multiple_sources.js`.
 */
object ExampleObject : UniversalExampleNode(
	exampleIdentifier = "com.company.team.project.library.single_source.js",
	parents = listOf(
		com.company.team.project.library.single_source.common.ExampleObject,
		com.company.team.project.common.single_source.js.ExampleObject,
		com.company.team.project.common.multiple_sources.js.ExampleObject,
	),
)

/**
 * Identifiers of the hierarchy reused by this node.
 */
fun exampleFunction(): Set<String> = ExampleObject.exampleIdentifiers()

/**
 * Message printed by the js of the library single_source module.
 */
val exampleValue: String = formatOutput(exampleFunction())
