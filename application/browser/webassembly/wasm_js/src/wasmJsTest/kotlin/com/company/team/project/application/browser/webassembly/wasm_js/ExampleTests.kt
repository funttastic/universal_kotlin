package com.company.team.project.application.browser.webassembly.wasm_js

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/**
 * Tests the hierarchy reused by the wasm_js family of the application/browser/webassembly/wasm_js module.
 */
class ExampleTests {

	@Test
	fun shouldReuseTheCommonHierarchy() {
		assertEquals(
			setOf(
				"com.company.team.project.application.browser.webassembly.wasm_js",
				"com.company.team.project.common.multiple_sources.common",
				"com.company.team.project.common.multiple_sources.wasm_js",
				"com.company.team.project.common.single_source.common",
				"com.company.team.project.common.single_source.wasm_js",
				"com.company.team.project.library.multiple_sources.common",
				"com.company.team.project.library.multiple_sources.wasm_js",
				"com.company.team.project.library.single_source.common",
				"com.company.team.project.library.single_source.wasm_js",
			),
			exampleFunction(),
		)
	}

	@Test
	fun shouldPrintTheCompleteHierarchy() {
		val value = exampleValue

		exampleFunction().forEach { identifier ->
			assertTrue(value.contains(identifier.removePrefix("com.company.team.project.")))
		}
	}
}
