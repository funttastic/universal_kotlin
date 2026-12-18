import com.company.team.project.universal.UniversalArtifactKind
import com.company.team.project.universal.UniversalModule
import com.company.team.project.universal.UniversalPlatform
import com.company.team.project.universal.UniversalSourceLayout

plugins {
	id("com.company.team.project.universal.kotlin-multiplatform")
	id("maven-publish")
}

universal {
	module = UniversalModule.librarySingleSource
	sourceLayout = UniversalSourceLayout.SINGLE_SOURCE
	artifactKind = UniversalArtifactKind.LIBRARY
	description = "Universal Kotlin multiplatform library using a single source folder."
	platforms(UniversalPlatform.library)
	dependsOn(UniversalModule.commonCore, UniversalModule.commonSingleSource, UniversalModule.commonMultipleSources)
}
