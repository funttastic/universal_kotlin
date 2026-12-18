package com.company.team.project.application.mobile.native.apple.ios

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/**
 * Tests the hierarchy reused by the ios family of the application/mobile/native/apple/ios module.
 */
class ExampleTests {

	@Test
	fun shouldReuseTheCommonHierarchy() {
		assertEquals(
			setOf(
				"com.company.team.project.application.mobile.native.apple.ios",
				"com.company.team.project.common.multiple_sources.apple",
				"com.company.team.project.common.multiple_sources.common",
				"com.company.team.project.common.multiple_sources.ios",
				"com.company.team.project.common.multiple_sources.native",
				"com.company.team.project.common.single_source.apple",
				"com.company.team.project.common.single_source.common",
				"com.company.team.project.common.single_source.ios",
				"com.company.team.project.common.single_source.native",
				"com.company.team.project.library.multiple_sources.apple",
				"com.company.team.project.library.multiple_sources.common",
				"com.company.team.project.library.multiple_sources.ios",
				"com.company.team.project.library.multiple_sources.native",
				"com.company.team.project.library.single_source.apple",
				"com.company.team.project.library.single_source.common",
				"com.company.team.project.library.single_source.ios",
				"com.company.team.project.library.single_source.native",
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
