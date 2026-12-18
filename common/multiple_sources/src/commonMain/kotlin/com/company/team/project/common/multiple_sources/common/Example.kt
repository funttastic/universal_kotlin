package com.company.team.project.common.multiple_sources.common

import com.company.team.project.common.core.UniversalExampleNode
import com.company.team.project.common.core.formatOutput

/**
 * Node of the universal hierarchy contributed by the common of the common multiple_sources module.
 *
 * It is the base of the hierarchy of the module.
 */
object ExampleObject : UniversalExampleNode(
	exampleIdentifier = "com.company.team.project.common.multiple_sources.common",
)

/**
 * Identifiers of the hierarchy reused by this node.
 */
fun exampleFunction(): Set<String> = ExampleObject.exampleIdentifiers()

/**
 * Message printed by the common of the common multiple_sources module.
 */
val exampleValue: String = formatOutput(exampleFunction())
