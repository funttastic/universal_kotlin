import com.company.team.project.universal.UniversalArtifactKind
import com.company.team.project.universal.UniversalModule
import com.company.team.project.universal.UniversalPlatform

plugins {
	id("com.company.team.project.universal.kotlin-multiplatform")
}

universal {
	module = UniversalModule.applicationBrowserWebassemblyWasmJs
	artifactKind = UniversalArtifactKind.BROWSER_APPLICATION
	description = "Universal Kotlin browser application compiled to WebAssembly."
	platforms(UniversalPlatform.WASM_JS)
	dependsOn(
		UniversalModule.commonSingleSource,
		UniversalModule.commonMultipleSources,
		UniversalModule.librarySingleSource,
		UniversalModule.libraryMultipleSources,
	)

	sourceSet("wasmJsMain") {
		dependencies {
			implementation(libs.kotlinx.browser)
		}
	}
}
