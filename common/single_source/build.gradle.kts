import com.company.team.project.universal.UniversalArtifactKind
import com.company.team.project.universal.UniversalModule
import com.company.team.project.universal.UniversalPlatform
import com.company.team.project.universal.UniversalSourceLayout

plugins {
	id("com.company.team.project.universal.kotlin-multiplatform")
	id("maven-publish")
}

universal {
	module = UniversalModule.commonSingleSource
	sourceLayout = UniversalSourceLayout.SINGLE_SOURCE
	artifactKind = UniversalArtifactKind.LIBRARY
	description = "Universal Kotlin common library using a single source folder, the hierarchy shared by every module."
	platforms(UniversalPlatform.library)
	dependsOn(UniversalModule.commonCore)
}
