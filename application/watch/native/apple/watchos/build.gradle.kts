import com.company.team.project.universal.UniversalArtifactKind
import com.company.team.project.universal.UniversalModule
import com.company.team.project.universal.UniversalPlatform

plugins {
	id("com.company.team.project.universal.kotlin-multiplatform")
}

universal {
	module = UniversalModule.applicationWatchNativeAppleWatchos
	artifactKind = UniversalArtifactKind.APPLE_FRAMEWORK
	appleFrameworkBaseName = "UniversalKotlinWatchos"
	description = "Universal Kotlin framework embedded by a watchOS application shell."
	platforms(UniversalPlatform.watchos)

	dependsOn(UniversalModule.commonCore)
}
