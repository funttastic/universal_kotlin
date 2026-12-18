package com.company.team.project.universal

/**
 * Kind of artifact a multiplatform universal module produces.
 */
enum class UniversalArtifactKind(
	val id: String,
	val title: String,
	val description: String,
) {
	/**
	 * Publishable multiplatform library.
	 */
	LIBRARY(
		id = "library",
		title = "Library",
		description = "Publishable multiplatform library tested on every target.",
	),

	/**
	 * Multiplatform application executed by a browser.
	 */
	BROWSER_APPLICATION(
		id = "browser_application",
		title = "Browser application",
		description = "Multiplatform application distributed as a web page executed by a browser.",
	),

	/**
	 * Multiplatform framework embedded by an Apple application shell.
	 */
	APPLE_FRAMEWORK(
		id = "apple_framework",
		title = "Apple framework",
		description = "Multiplatform framework embedded by an Apple application shell.",
	),
	;

	override fun toString(): String = title
}
