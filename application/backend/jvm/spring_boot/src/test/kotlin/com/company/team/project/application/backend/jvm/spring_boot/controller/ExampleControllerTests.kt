package com.company.team.project.application.backend.jvm.spring_boot.controller

import com.company.team.project.application.backend.jvm.spring_boot.exampleFunction
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/**
 * Tests the message served by the backend application.
 */
class ExampleControllerTests {

	@Test
	fun shouldServeTheHierarchyAsAResponsiveHtmlDocument() {
		val response = ExampleController().exampleMethod()
		val body = response.body.orEmpty()

		assertEquals(200, response.statusCode.value())
		assertTrue(body.contains("<!DOCTYPE html>"))
		assertTrue(body.contains("name=\"viewport\""))

		exampleFunction().forEach { identifier ->
			assertTrue(body.contains(identifier.removePrefix("com.company.team.project.")))
		}
	}
}
