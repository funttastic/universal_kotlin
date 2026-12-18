package com.company.team.project.common.core

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/**
 * Tests the formatting of the hierarchy for every kind of screen.
 */
class PrettyPrinterTests {

	private val identifiers = setOf(
		"com.company.team.project.common.core",
		"com.company.team.project.common.core.jvm",
	)

	@Test
	fun shouldPrintOneEntryPerLineWithoutTheBasePackage() {
		assertEquals(
			"common.core\ncommon.core.jvm",
			formatOutput(identifiers, OutputType.PLAIN),
		)
	}

	@Test
	fun shouldSortAndDeduplicateTheEntries() {
		val duplicated = listOf(
			"com.company.team.project.common.core.jvm",
			"com.company.team.project.common.core",
			"com.company.team.project.common.core.jvm",
		)

		assertEquals(
			"common.core\ncommon.core.jvm",
			formatOutput(duplicated, OutputType.PLAIN),
		)
	}

	@Test
	fun shouldPrintAnEmptyOutputWhenThereIsNoEntry() {
		assertEquals("", formatOutput(emptyList(), OutputType.PLAIN))
	}

	@Test
	fun shouldRenderEveryEntryInTheBrowserOutput() {
		val output = formatOutput(identifiers, OutputType.BROWSER)

		assertTrue(output.contains("Universal Kotlin"))
		assertTrue(output.contains("One language to rule them all!"))
		assertTrue(output.contains("""<li class="universal-example__entry">common.core</li>"""))
		assertTrue(output.contains("""<li class="universal-example__entry">common.core.jvm</li>"""))
	}

	@Test
	fun shouldRenderTheBrowserOutputResponsive() {
		val output = formatOutput(identifiers, OutputType.BROWSER)

		assertTrue(output.contains("clamp("))
		assertTrue(output.contains("@media"))
		assertTrue(output.contains("auto-fit"))
	}

	@Test
	fun shouldCenterTheTerminalOutputWithinTheWidth() {
		val output = formatOutput(identifiers, OutputType.TERMINAL, width = 117)
		val entryLine = output.lines().first { line -> line.trim() == "common.core" }

		assertEquals(" ".repeat(53) + "common.core", entryLine)
		assertTrue(output.contains("One language to rule them all!"))
	}

	@Test
	fun shouldWrapTheBrowserOutputIntoACompleteHtmlDocument() {
		val document = formatHtmlDocument(formatOutput(identifiers, OutputType.BROWSER), "Universal Kotlin")

		assertTrue(document.startsWith("<!DOCTYPE html>"))
		assertTrue(document.contains("""<meta name="viewport" content="width=device-width, initial-scale=1">"""))
		assertTrue(document.contains("<title>Universal Kotlin</title>"))
		assertTrue(document.contains("universal-example__entry"))
		assertTrue(document.endsWith("</html>"))
	}

	@Test
	fun shouldCenterStringsWithoutTruncatingThem() {
		assertEquals("  entry", centerString("entry", 9))
		assertEquals("entry", centerString("entry", 2))
	}
}
