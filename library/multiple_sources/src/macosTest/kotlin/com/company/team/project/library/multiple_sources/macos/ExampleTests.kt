package com.company.team.project.library.multiple_sources.macos

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/**
 * Tests the hierarchy reused by the macos family of the library/multiple_sources module.
 */
class ExampleTests {

	@Test
	fun shouldReuseTheCommonHierarchy() {
		assertEquals(
			setOf(
				"com.company.team.project.common.multiple_sources.apple",
				"com.company.team.project.common.multiple_sources.common",
				"com.company.team.project.common.multiple_sources.macos",
				"com.company.team.project.common.multiple_sources.native",
				"com.company.team.project.common.single_source.apple",
				"com.company.team.project.common.single_source.common",
				"com.company.team.project.common.single_source.macos",
				"com.company.team.project.common.single_source.native",
				"com.company.team.project.library.multiple_sources.apple",
				"com.company.team.project.library.multiple_sources.common",
				"com.company.team.project.library.multiple_sources.macos",
				"com.company.team.project.library.multiple_sources.native",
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
