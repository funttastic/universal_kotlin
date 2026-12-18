import com.company.team.project.universal.UniversalArtifactKind
import com.company.team.project.universal.UniversalModule
import com.company.team.project.universal.UniversalPlatform

plugins {
	id("com.company.team.project.universal.kotlin-multiplatform")
}

universal {
	module = UniversalModule.applicationBrowserJsVanilla
	artifactKind = UniversalArtifactKind.BROWSER_APPLICATION
	description = "Universal Kotlin browser application written in JavaScript without a user interface framework."
	platforms(UniversalPlatform.JS)
	dependsOn(
		UniversalModule.commonSingleSource,
		UniversalModule.commonMultipleSources,
		UniversalModule.librarySingleSource,
		UniversalModule.libraryMultipleSources,
	)

	sourceSet("jsMain") {
		dependencies {
			implementation(libs.kotlinx.browser)
		}
	}
}
