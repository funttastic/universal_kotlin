package com.company.team.project.application.script.jvm.script

import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * Tests the hierarchy reused by the application script jvm script.
 */
class ExampleTests {

	@Test
	fun shouldReuseTheCommonHierarchy() {
		assertEquals(
			setOf(
				"com.company.team.project.application.script.jvm.script",
				"com.company.team.project.common.multiple_sources.common",
				"com.company.team.project.common.multiple_sources.jvm",
				"com.company.team.project.common.single_source.common",
				"com.company.team.project.common.single_source.jvm",
				"com.company.team.project.library.multiple_sources.common",
				"com.company.team.project.library.multiple_sources.jvm",
				"com.company.team.project.library.single_source.common",
				"com.company.team.project.library.single_source.jvm",
			),
			exampleFunction(),
		)
	}
}
