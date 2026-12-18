import com.company.team.project.universal.UniversalArtifactKind
import com.company.team.project.universal.UniversalModule
import com.company.team.project.universal.UniversalPlatform
import com.company.team.project.universal.UniversalSourceLayout

plugins {
	id("com.company.team.project.universal.kotlin-multiplatform")
	id("maven-publish")
}

universal {
	module = UniversalModule.libraryMultipleSources
	sourceLayout = UniversalSourceLayout.MULTIPLE_SOURCES
	artifactKind = UniversalArtifactKind.LIBRARY
	description = "Universal Kotlin multiplatform library using the multiplatform multiple sources folders."
	platforms(UniversalPlatform.library)
	dependsOn(UniversalModule.commonCore, UniversalModule.commonSingleSource, UniversalModule.commonMultipleSources)
}
