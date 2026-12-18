package com.company.team.project.application.backend.jvm.spring_boot

import com.company.team.project.common.core.UniversalExampleNode
import com.company.team.project.common.core.formatOutput

/**
 * Node of the universal hierarchy contributed by the application backend jvm spring_boot.
 *
 * It reuses the hierarchy of the common and library modules of the Java Virtual Machine.
 */
object ExampleObject : UniversalExampleNode(
	exampleIdentifier = "com.company.team.project.application.backend.jvm.spring_boot",
	parents = listOf(
		com.company.team.project.common.single_source.jvm.ExampleObject,
		com.company.team.project.common.multiple_sources.jvm.ExampleObject,
		com.company.team.project.library.single_source.jvm.ExampleObject,
		com.company.team.project.library.multiple_sources.jvm.ExampleObject,
	),
)

/**
 * Identifiers of the hierarchy reused by this node.
 */
fun exampleFunction(): Set<String> = ExampleObject.exampleIdentifiers()

/**
 * Message printed by the application backend jvm spring_boot.
 */
val exampleValue: String = formatOutput(exampleFunction())
