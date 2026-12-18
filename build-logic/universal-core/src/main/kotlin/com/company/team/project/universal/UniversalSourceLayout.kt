package com.company.team.project.universal

/**
 * Folder layout used by the sources of a universal module.
 */
enum class UniversalSourceLayout(
	val id: String,
	val title: String,
	val description: String,
) {
	/**
	 * Every platform lives under the same `src/main` and `src/test` folders, in a folder named after
	 * the platform family.
	 */
	SINGLE_SOURCE(
		id = "single_source",
		title = "Single source",
		description = "All the platforms share the same source folder, in a folder named after the platform family.",
	),

	/**
	 * Every source set uses the folder layout adopted by the Kotlin Multiplatform plugin.
	 */
	MULTIPLE_SOURCES(
		id = "multiple_sources",
		title = "Multiple sources",
		description = "Every source set uses its own folder, following the Kotlin Multiplatform plugin layout.",
	),
	;

	override fun toString(): String = title
}
