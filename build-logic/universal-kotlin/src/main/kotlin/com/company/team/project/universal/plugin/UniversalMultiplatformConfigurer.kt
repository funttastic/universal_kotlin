package com.company.team.project.universal.plugin

import com.company.team.project.universal.UniversalArtifactKind
import com.company.team.project.universal.UniversalExtension
import com.company.team.project.universal.UniversalModule
import com.company.team.project.universal.UniversalPlatform
import com.company.team.project.universal.UniversalSourceLayout
import com.company.team.project.universal.UniversalVersions
import org.gradle.api.Project
import org.gradle.api.tasks.bundling.Jar
import org.gradle.api.publish.PublishingExtension
import org.gradle.api.publish.maven.MavenPublication
import org.gradle.api.tasks.testing.Test
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension
import org.jetbrains.kotlin.gradle.targets.js.dsl.KotlinJsTargetDsl
import org.jetbrains.kotlin.gradle.targets.js.dsl.KotlinWasmJsTargetDsl
import org.jetbrains.kotlin.gradle.plugin.mpp.KotlinNativeTarget

/**
 * Configures a Kotlin Multiplatform module following the conventions of the universal project.
 *
 * The configurer is the piece of the hierarchy shared by every multiplatform module: modules only
 * declare their registry entry, their platforms, their source layout and their artifact kind, and
 * this class derives coordinates, targets, source folders, test setup and publications from them.
 */
internal class UniversalMultiplatformConfigurer(
	private val project: Project,
	private val extension: UniversalExtension,
) {

	/**
	 * Registry entry of the module.
	 */
	private val module: UniversalModule
		get() = extension.resolvedModule

	/**
	 * Kotlin Multiplatform extension of the module.
	 */
	private val kotlin: KotlinMultiplatformExtension =
		project.extensions.getByType(KotlinMultiplatformExtension::class.java)

	/**
	 * Tells whether the module itself was already configured.
	 */
	private var isModuleConfigured: Boolean = false

	/**
	 * Configures the module. The Kotlin Multiplatform plugin creates the targets while the build
	 * script is evaluated, so the configuration happens as soon as the platforms are declared, and
	 * the modules and source sets declared afterwards are applied to the existing source sets.
	 */
	fun configure() {
		if (!extension.arePlatformsRegistered) {
			return
		}

		UniversalCoordinates.applyTo(project)

		if (!isModuleConfigured) {
			isModuleConfigured = true

			configureToolchain()
			configurePlatforms()
			configureSourceLayouts()
			configureTests()
			configureVerification()
			configurePublications()
		}

		configureDependencies()
		configureSourceSets()
	}

	/**
	 * Adds the modules of the universal hierarchy the module depends on. Declaring them on the common
	 * source set is enough: every platform compilation resolves the variant that matches it.
	 */
	private fun configureDependencies() {
		if (extension.dependencies.isEmpty() || extension.areDependenciesApplied) {
			return
		}

		extension.markDependenciesApplied()

		kotlin.sourceSets.named("commonMain") { sourceSet ->
			sourceSet.dependencies { dependencies ->
				extension.dependencies.forEach { module ->
					val project = dependencies.project(":${module.projectName}")

					if (UniversalArtifactKind.LIBRARY == extension.artifactKind) {
						dependencies.api(project)
					} else {
						dependencies.implementation(project)
					}
				}
			}
		}
	}

	/**
	 * Applies the configuration declared for each source set of the module.
	 */
	private fun configureSourceSets() {
		val configurations = extension.sourceSetConfigurations

		if (extension.appliedSourceSetConfigurations == configurations.size) {
			return
		}

		configurations.drop(extension.appliedSourceSetConfigurations).forEach { (name, configuration) ->
			val sourceSet = kotlin.sourceSets.findByName(name) ?: throw IllegalStateException(
				"The source set \"$name\" does not exist in the universal module \"${module.projectName}\"."
			)

			configuration(sourceSet)
		}

		extension.markSourceSetConfigurationsApplied(configurations.size)
	}

	/**
	 * Registers the task that verifies the module: every test of every target plus the artifact of
	 * the module.
	 */
	private fun configureVerification() {
		project.tasks.register("universalVerify") { task ->
			task.group = "verification"
			task.description = "Verifies the universal module ${module.projectName}: every test of every target and its artifact."

			task.dependsOn("allTests")

			if (UniversalArtifactKind.BROWSER_APPLICATION == extension.artifactKind) {
				extension.platforms.forEach { platform ->
					task.dependsOn("${platform.targetName}BrowserDistribution")
				}
			} else {
				task.dependsOn("assemble")
			}
		}
	}

	/**
	 * Targets the Java version shared by every module of the project. The toolchain gives the
	 * compilations a JDK able to compile Java sources, no matter which JVM runs Gradle.
	 */
	private fun configureToolchain() {
		kotlin.jvmToolchain(UniversalCoordinates.javaVersion)
	}

	/**
	 * Registers one target for each platform declared by the module.
	 */
	private fun configurePlatforms() {
		require(extension.platforms.isNotEmpty()) {
			"The platforms of the universal module \"${module.projectName}\" must be declared, " +
				"for instance: universal { platforms(UniversalPlatform.JVM) }."
		}

		extension.platforms.forEach { platform -> registerTarget(platform) }
	}

	/**
	 * Registers the target of a platform and configures the artifact it produces.
	 */
	private fun registerTarget(platform: UniversalPlatform) {
		when (platform) {
			UniversalPlatform.JVM -> kotlin.jvm()

			UniversalPlatform.ANDROID -> kotlin.androidTarget()

			UniversalPlatform.JS -> kotlin.js {
				configureJavaScriptTarget(this)
			}

			UniversalPlatform.WASM_JS -> kotlin.wasmJs {
				configureWebAssemblyTarget(this)
			}

			UniversalPlatform.LINUX_X64 -> kotlin.linuxX64 {
				configureNativeTarget(this)
			}

			UniversalPlatform.LINUX_ARM64 -> kotlin.linuxArm64 {
				configureNativeTarget(this)
			}

			UniversalPlatform.MACOS_ARM64 -> kotlin.macosArm64 {
				configureNativeTarget(this)
			}

			UniversalPlatform.IOS_X64 -> kotlin.iosX64 {
				configureAppleTarget(this)
			}

			UniversalPlatform.IOS_ARM64 -> kotlin.iosArm64 {
				configureAppleTarget(this)
			}

			UniversalPlatform.IOS_SIMULATOR_ARM64 -> kotlin.iosSimulatorArm64 {
				configureAppleTarget(this)
			}

			UniversalPlatform.TVOS_ARM64 -> kotlin.tvosArm64 {
				configureAppleTarget(this)
			}

			UniversalPlatform.TVOS_SIMULATOR_ARM64 -> kotlin.tvosSimulatorArm64 {
				configureAppleTarget(this)
			}

			UniversalPlatform.WATCHOS_ARM64 -> kotlin.watchosArm64 {
				configureAppleTarget(this)
			}

			UniversalPlatform.WATCHOS_SIMULATOR_ARM64 -> kotlin.watchosSimulatorArm64 {
				configureAppleTarget(this)
			}

			UniversalPlatform.MINGW_X64 -> kotlin.mingwX64 {
				configureNativeTarget(this)
			}
		}
	}

	/**
	 * Configures a JavaScript or WebAssembly target: browser applications are bundled for the
	 * browser, every other module runs its tests on Node.js.
	 */
	private fun configureJavaScriptTarget(target: KotlinJsTargetDsl) {
		if (UniversalArtifactKind.BROWSER_APPLICATION == extension.artifactKind) {
			target.binaries.executable()

			target.browser { browser ->
				browser.commonWebpackConfig { webpack ->
					webpack.outputFileName = UniversalPublishing.bundleFileName
				}
			}
		} else {
			target.nodejs()
		}
	}

	/**
	 * Configures a WebAssembly target: browser applications are bundled for the browser, every other
	 * module runs its tests on Node.js.
	 */
	private fun configureWebAssemblyTarget(target: KotlinWasmJsTargetDsl) {
		if (UniversalArtifactKind.BROWSER_APPLICATION == extension.artifactKind) {
			target.binaries.executable()

			target.browser { browser ->
				browser.commonWebpackConfig { webpack ->
					webpack.outputFileName = UniversalPublishing.bundleFileName
				}
			}
		} else {
			target.nodejs()
		}
	}

	/**
	 * Configures a native target. Native libraries are linked by the test binaries, so a library
	 * needs no extra binary declaration.
	 */
	private fun configureNativeTarget(target: KotlinNativeTarget) {
		configureAppleTarget(target)
	}

	/**
	 * Configures a native target that can produce an Apple framework.
	 */
	private fun configureAppleTarget(target: KotlinNativeTarget) {
		if (UniversalArtifactKind.APPLE_FRAMEWORK == extension.artifactKind) {
			target.binaries.framework {
				baseName = extension.appleFrameworkBaseName ?: module.projectName
				isStatic = true
			}
		}
	}

	/**
	 * Applies the source folders of the layout declared by the module.
	 */
	private fun configureSourceLayouts() {
		if (UniversalSourceLayout.SINGLE_SOURCE != extension.sourceLayout) {
			return
		}

		kotlin.sourceSets.configureEach { sourceSet ->
			val compilation = if (sourceSet.name.endsWith("Test")) "test" else "main"

			val family = sourceSet.name
				.removeSuffix("Main")
				.removeSuffix("Test")
				.toSnakeCase()

			val groupPath = project.group.toString().replace('.', '/')
			val familyPath = "$groupPath/${module.relativePath}/$family"

			sourceSet.kotlin.setSrcDirs(listOf("src/$compilation/kotlin/$familyPath"))
			sourceSet.resources.setSrcDirs(listOf("src/$compilation/resources/$familyPath"))
		}
	}

	/**
	 * Gives every module the same test setup: `kotlin.test` on the common test source set and the
	 * JUnit Platform on the Java Virtual Machine.
	 */
	private fun configureTests() {
		kotlin.sourceSets.named("commonTest") { sourceSet ->
			sourceSet.dependencies { dependencies ->
				dependencies.implementation("org.jetbrains.kotlin:kotlin-test:${UniversalVersions.kotlin}")
			}
		}

		project.tasks.withType(Test::class.java).configureEach { test ->
			test.useJUnitPlatform()
		}

	}

	/**
	 * Publishes the module to the local Maven repository with the metadata required by Maven Central,
	 * for the modules that apply the `maven-publish` plugin.
	 */
	private fun configurePublications() {
		project.pluginManager.withPlugin("maven-publish") {
			configurePublicationsOfLibrary()
		}
	}

	/**
	 * Configures every publication of a publishable module.
	 */
	private fun configurePublicationsOfLibrary() {
		val javadocJar = project.tasks.register("universalJavadocJar", Jar::class.java) { jar ->
			jar.archiveClassifier.set("javadoc")
			jar.description = "Documentation archive required by Maven Central."
		}

		project.extensions.configure(PublishingExtension::class.java) { publishing ->
			publishing.repositories { repositories ->
				repositories.mavenLocal()
			}

			publishing.publications.withType(MavenPublication::class.java).configureEach { publication ->
				publication.artifact(javadocJar)

				publication.pom { pom ->
					pom.name.set(module.title)
					pom.description.set(extension.resolvedDescription)
					pom.url.set(UniversalPublishing.projectUrl)

					pom.licenses { licenses ->
						licenses.license { license ->
							license.name.set(UniversalPublishing.licenseName)
							license.url.set(UniversalPublishing.licenseUrl)
							license.distribution.set(UniversalPublishing.licenseDistribution)
						}
					}

					pom.developers { developers ->
						developers.developer { developer ->
							developer.name.set(UniversalPublishing.developerName)
						}
					}

					pom.scm { scm ->
						scm.url.set(UniversalPublishing.projectUrl)
						scm.connection.set(UniversalPublishing.scmConnection)
						scm.developerConnection.set(UniversalPublishing.scmDeveloperConnection)
					}

					pom.issueManagement { management ->
						management.system.set(UniversalPublishing.issueManagementSystem)
						management.url.set(UniversalPublishing.issueManagementUrl)
					}
				}
			}
		}
	}
}
