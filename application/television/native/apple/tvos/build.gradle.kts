import com.company.team.project.universal.UniversalArtifactKind
import com.company.team.project.universal.UniversalModule
import com.company.team.project.universal.UniversalPlatform

plugins {
	id("com.company.team.project.universal.kotlin-multiplatform")
}

universal {
	module = UniversalModule.applicationTelevisionNativeAppleTvos
	artifactKind = UniversalArtifactKind.APPLE_FRAMEWORK
	appleFrameworkBaseName = "UniversalKotlinTvos"
	description = "Universal Kotlin framework embedded by a tvOS application shell."
	platforms(UniversalPlatform.tvos)

	dependsOn(UniversalModule.commonCore)
}
