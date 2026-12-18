package com.company.team.project.universal

/**
 * Operating systems able to host the compilation of a [UniversalPlatform].
 */
enum class UniversalOperatingSystem(
	val id: String,
	val title: String,
) {
	LINUX("linux", "Linux"),
	MACOS("macos", "macOS"),
	WINDOWS("windows", "Windows"),
	;

	override fun toString(): String = title

	companion object {

		/**
		 * Operating system running the current build.
		 */
		val current: UniversalOperatingSystem
			get() {
				val name = System.getProperty("os.name").lowercase()

				return when {
					name.contains("mac") || name.contains("darwin") -> MACOS
					name.contains("win") -> WINDOWS
					else -> LINUX
				}
			}

		/**
		 * Every operating system, used by platforms supported everywhere.
		 */
		val all: Set<UniversalOperatingSystem> = entries.toSet()

		/**
		 * Operating systems based on Unix, used by the platforms that compile with the Kotlin/Native toolchain.
		 */
		val unix: Set<UniversalOperatingSystem> = setOf(LINUX, MACOS)
	}
}
