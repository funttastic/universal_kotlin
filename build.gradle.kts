plugins {
	// The Kotlin Gradle plugin is declared once, at the root, so every module shares the same plugin
	// classpath and the same build services.
	alias(libs.plugins.kotlin.multiplatform) apply false
	alias(libs.plugins.kotlin.jvm) apply false
	alias(libs.plugins.kotlin.spring) apply false

	id("com.company.team.project.universal.root")
}
