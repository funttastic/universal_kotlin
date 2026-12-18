package com.company.team.project.application.browser.webassembly.wasm_js

import com.company.team.project.common.core.UniversalExampleNode
import com.company.team.project.common.core.formatOutput

/**
 * Node of the universal hierarchy contributed by the wasm js of the application browser webassembly wasm_js module.
 *
 * It reuses the hierarchy of `com.company.team.project.common.single_source.wasm_js`, `com.company.team.project.common.multiple_sources.wasm_js`, `com.company.team.project.library.single_source.wasm_js`, `com.company.team.project.library.multiple_sources.wasm_js`.
 */
object ExampleObject : UniversalExampleNode(
	exampleIdentifier = "com.company.team.project.application.browser.webassembly.wasm_js",
	parents = listOf(
		com.company.team.project.common.single_source.wasm_js.ExampleObject,
		com.company.team.project.common.multiple_sources.wasm_js.ExampleObject,
		com.company.team.project.library.single_source.wasm_js.ExampleObject,
		com.company.team.project.library.multiple_sources.wasm_js.ExampleObject,
	),
)

/**
 * Identifiers of the hierarchy reused by this node.
 */
fun exampleFunction(): Set<String> = ExampleObject.exampleIdentifiers()

/**
 * Message printed by the wasm js of the application browser webassembly wasm_js module.
 */
val exampleValue: String = formatOutput(exampleFunction())
