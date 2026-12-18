package com.company.team.project.application.mobile.native.apple.ios

import com.company.team.project.common.core.UniversalExampleNode
import com.company.team.project.common.core.formatOutput

/**
 * Node of the universal hierarchy contributed by the ios of the application mobile native apple ios module.
 *
 * It reuses the hierarchy of `com.company.team.project.common.single_source.ios`, `com.company.team.project.common.multiple_sources.ios`, `com.company.team.project.library.single_source.ios`, `com.company.team.project.library.multiple_sources.ios`.
 */
object ExampleObject : UniversalExampleNode(
	exampleIdentifier = "com.company.team.project.application.mobile.native.apple.ios",
	parents = listOf(
		com.company.team.project.common.single_source.ios.ExampleObject,
		com.company.team.project.common.multiple_sources.ios.ExampleObject,
		com.company.team.project.library.single_source.ios.ExampleObject,
		com.company.team.project.library.multiple_sources.ios.ExampleObject,
	),
)

/**
 * Identifiers of the hierarchy reused by this node.
 */
fun exampleFunction(): Set<String> = ExampleObject.exampleIdentifiers()

/**
 * Message printed by the ios of the application mobile native apple ios module.
 */
val exampleValue: String = formatOutput(exampleFunction())
