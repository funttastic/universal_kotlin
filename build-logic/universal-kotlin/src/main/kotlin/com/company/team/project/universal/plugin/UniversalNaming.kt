package com.company.team.project.universal.plugin

/**
 * Converts a camel case name to its snake case counterpart, used by the single source folder layout
 * and by the package names of the platforms.
 */
internal fun String.toSnakeCase(): String = buildString {
	this@toSnakeCase.forEachIndexed { index, character ->
		if (character.isUpperCase()) {
			if (index > 0 && !this@toSnakeCase[index - 1].isUpperCase() && this@toSnakeCase[index - 1] != '_') {
				append('_')
			}

			append(character.lowercaseChar())
		} else {
			append(character)
		}
	}
}
