package com.company.team.project.application.watch.native.apple.watchos

import com.company.team.project.common.core.UniversalExampleNode
import com.company.team.project.common.core.formatOutput

/**
 * Node of the universal hierarchy contributed by the watchos of the application watch native apple watchos module.
 *
 * It is the base of the hierarchy of the module.
 */
object ExampleObject : UniversalExampleNode(
	exampleIdentifier = "com.company.team.project.application.watch.native.apple.watchos",
)

/**
 * Identifiers of the hierarchy reused by this node.
 */
fun exampleFunction(): Set<String> = ExampleObject.exampleIdentifiers()

/**
 * Message printed by the watchos of the application watch native apple watchos module.
 */
val exampleValue: String = formatOutput(exampleFunction())
