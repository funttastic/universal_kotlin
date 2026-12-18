package com.company.team.project.application.browser.webassembly.wasm_js

import com.company.team.project.common.core.OutputType
import com.company.team.project.common.core.formatOutput
import kotlinx.browser.document

/**
 * Entry point of the browser application: renders the message of the universal hierarchy in the page.
 */
fun main() {
	val target = document.getElementById("target") ?: return

	target.innerHTML = formatOutput(exampleFunction(), OutputType.BROWSER)
}
