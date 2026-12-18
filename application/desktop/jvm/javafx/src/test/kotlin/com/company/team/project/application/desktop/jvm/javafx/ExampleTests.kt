package com.company.team.project.application.desktop.jvm.javafx

import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * Tests the hierarchy reused by the application desktop jvm javafx.
 */
class ExampleTests {

	@Test
	fun shouldReuseTheCommonHierarchy() {
		assertEquals(
			setOf(
				"com.company.team.project.application.desktop.jvm.javafx",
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
