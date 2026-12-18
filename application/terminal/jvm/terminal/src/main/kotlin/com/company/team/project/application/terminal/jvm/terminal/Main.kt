package com.company.team.project.application.terminal.jvm.terminal

import com.company.team.project.common.core.OutputType
import com.company.team.project.common.core.formatOutput
import org.jline.terminal.TerminalBuilder

/**
 * Width used when the terminal does not report its own width.
 */
private const val defaultTerminalWidth: Int = 117

/**
 * Prints the hierarchy reused by the terminal application, centered for the width of the terminal.
 */
fun main() {
	val terminal = TerminalBuilder.builder().dumb(true).build()
	val width = terminal.width.takeIf { width -> width > 0 } ?: defaultTerminalWidth

	println(formatOutput(exampleFunction(), OutputType.TERMINAL, width))
}
