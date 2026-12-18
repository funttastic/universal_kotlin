package com.company.team.project.universal.plugin

/**
 * Metadata shared by every publication of the universal project.
 */
internal object UniversalPublishing {

	const val projectUrl: String = "https://github.com/funttastic/universal_kotlin"

	const val licenseName: String = "Apache License 2.0"

	const val licenseUrl: String = "$projectUrl/blob/production/license.md"

	const val licenseDistribution: String = "repo"

	const val developerName: String = "funttastic"

	const val scmConnection: String = "scm:git:git://github.com/funttastic/universal_kotlin.git"

	const val scmDeveloperConnection: String = "scm:git:ssh://github.com/funttastic/universal_kotlin.git"

	const val issueManagementSystem: String = "github"

	const val issueManagementUrl: String = "$projectUrl/issues"

	/**
	 * Name of the bundle produced by the browser applications.
	 */
	const val bundleFileName: String = "main.bundle.js"
}
