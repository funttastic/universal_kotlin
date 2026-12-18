import com.company.team.project.universal.UniversalArtifactKind
import com.company.team.project.universal.UniversalModule
import com.company.team.project.universal.UniversalPlatform

plugins {
	id("com.company.team.project.universal.kotlin-multiplatform")
}

universal {
	module = UniversalModule.applicationBrowserJsSpaReact
	artifactKind = UniversalArtifactKind.BROWSER_APPLICATION
	description = "Universal Kotlin single page browser application written in JavaScript with React."
	platforms(UniversalPlatform.JS)
	dependsOn(
		UniversalModule.commonSingleSource,
		UniversalModule.commonMultipleSources,
		UniversalModule.librarySingleSource,
		UniversalModule.libraryMultipleSources,
	)

	sourceSet("jsMain") {
		dependencies {
			implementation(libs.kotlin.react)
			implementation(libs.kotlin.react.dom)
			implementation(libs.kotlinx.browser)

			npm("react", libs.versions.react.get())
			npm("react-dom", libs.versions.react.get())
		}
	}
}
