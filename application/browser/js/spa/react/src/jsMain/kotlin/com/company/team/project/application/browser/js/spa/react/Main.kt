package com.company.team.project.application.browser.js.spa.react

import com.company.team.project.common.core.universalExampleStyleSheet
import web.dom.document
import react.create
import react.dom.client.createRoot

/**
 * Entry point of the single page application: applies the shared style sheet of the universal
 * project and renders the root component inside the page.
 */
fun main() {
	applySharedStyleSheet()

	val container = document.querySelector("#root") ?: return

	createRoot(container).render(RootComponent.create())
}

/**
 * Appends the style sheet shared by every browser output of the universal project.
 */
private fun applySharedStyleSheet() {
	val style = document.createElement("style")
	style.textContent = universalExampleStyleSheet

	document.head.appendChild(style)
}
