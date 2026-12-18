package com.company.team.project.application.television.native.apple.tvos

import com.company.team.project.common.core.UniversalExampleNode
import com.company.team.project.common.core.formatOutput

/**
 * Node of the universal hierarchy contributed by the tvos of the application television native apple tvos module.
 *
 * It is the base of the hierarchy of the module.
 */
object ExampleObject : UniversalExampleNode(
	exampleIdentifier = "com.company.team.project.application.television.native.apple.tvos",
)

/**
 * Identifiers of the hierarchy reused by this node.
 */
fun exampleFunction(): Set<String> = ExampleObject.exampleIdentifiers()

/**
 * Message printed by the tvos of the application television native apple tvos module.
 */
val exampleValue: String = formatOutput(exampleFunction())
