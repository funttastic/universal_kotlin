import com.company.team.project.universal.UniversalArtifactKind
import com.company.team.project.universal.UniversalModule
import com.company.team.project.universal.UniversalPlatform
import com.company.team.project.universal.UniversalSourceLayout

plugins {
	id("com.company.team.project.universal.kotlin-multiplatform")
	id("maven-publish")
}

universal {
	module = UniversalModule.commonCore
	sourceLayout = UniversalSourceLayout.MULTIPLE_SOURCES
	artifactKind = UniversalArtifactKind.LIBRARY
	description = "Universal Kotlin core: the hierarchy shared and reused by every module of the project."
	platforms(UniversalPlatform.core)
}
