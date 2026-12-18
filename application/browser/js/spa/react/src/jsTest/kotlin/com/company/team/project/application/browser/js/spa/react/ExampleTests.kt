package com.company.team.project.application.browser.js.spa.react

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/**
 * Tests the hierarchy reused by the js family of the application/browser/js/spa/react module.
 */
class ExampleTests {

	@Test
	fun shouldReuseTheCommonHierarchy() {
		assertEquals(
			setOf(
				"com.company.team.project.application.browser.js.spa.react",
				"com.company.team.project.common.multiple_sources.common",
				"com.company.team.project.common.multiple_sources.js",
				"com.company.team.project.common.single_source.common",
				"com.company.team.project.common.single_source.js",
				"com.company.team.project.library.multiple_sources.common",
				"com.company.team.project.library.multiple_sources.js",
				"com.company.team.project.library.single_source.common",
				"com.company.team.project.library.single_source.js",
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
