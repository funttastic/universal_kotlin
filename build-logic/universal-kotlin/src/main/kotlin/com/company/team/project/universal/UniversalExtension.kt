package com.company.team.project.universal

import org.jetbrains.kotlin.gradle.plugin.KotlinSourceSet

/**
 * Configuration block of the universal convention plugins.
 *
 * Every module of the universal hierarchy declares which entry of [UniversalModule] it is, which
 * [UniversalPlatform]s it supports and, when applicable, how it is packaged. Everything else —
 * coordinates, source folders, target registration, test dependencies and publications — is
 * configured by the convention plugins, so modules share the same hierarchy instead of repeating
 * configuration.
 *
 * The platforms are registered as soon as they are declared, because the Kotlin Multiplatform plugin
 * creates its targets and tasks during the evaluation of the build script. Declare [module],
 * [sourceLayout], [artifactKind] and [description] before the platforms; [dependsOn] and [sourceSet]
 * can be declared anywhere in the block.
 */
open class UniversalExtension internal constructor(
	private val configureModule: (UniversalExtension) -> Unit,
) {

	/**
	 * Registry entry of the module being configured.
	 */
	var module: UniversalModule? = null
		set(value) {
			checkPlatformsAreNotRegistered("module")
			field = value
		}

	/**
	 * Folder layout of the sources of the module.
	 */
	var sourceLayout: UniversalSourceLayout = UniversalSourceLayout.MULTIPLE_SOURCES
		set(value) {
			checkPlatformsAreNotRegistered("sourceLayout")
			field = value
		}

	/**
	 * Kind of artifact the module produces.
	 */
	var artifactKind: UniversalArtifactKind = UniversalArtifactKind.LIBRARY
		set(value) {
			checkPlatformsAreNotRegistered("artifactKind")
			field = value
		}

	/**
	 * Description used by the reports and by the publications of the module.
	 */
	var description: String? = null
		set(value) {
			checkPlatformsAreNotRegistered("description")
			field = value
		}

	/**
	 * Base name of the framework produced by an Apple framework module.
	 */
	var appleFrameworkBaseName: String? = null
		set(value) {
			checkPlatformsAreNotRegistered("appleFrameworkBaseName")
			field = value
		}

	/**
	 * Entry point of a JVM application.
	 */
	var mainClass: String? = null

	/**
	 * Platforms supported by the module.
	 */
	val platforms: MutableList<UniversalPlatform> = mutableListOf()

	/**
	 * Modules of the universal hierarchy the module depends on.
	 */
	val dependencies: MutableList<UniversalModule> = mutableListOf()

	/**
	 * Configurations of source sets.
	 */
	val sourceSetConfigurations: MutableList<Pair<String, KotlinSourceSet.() -> Unit>> = mutableListOf()

	/**
	 * Tells whether the platforms of the module were already registered.
	 */
	internal var arePlatformsRegistered: Boolean = false
		private set

	/**
	 * Tells whether the module dependencies were already added to the source sets.
	 */
	internal var areDependenciesApplied: Boolean = false
	private set

	/**
	 * Number of source set configurations already applied.
	 */
	internal var appliedSourceSetConfigurations: Int = 0
		private set

	/**
	 * Declares every platform supported by the module.
	 */
	fun platforms(vararg platforms: UniversalPlatform) {
		register(platforms.toList())
	}

	/**
	 * Declares every platform of a platform set, such as [UniversalPlatform.library].
	 */
	fun platforms(platforms: List<UniversalPlatform>) {
		register(platforms)
	}

	/**
	 * Declares a single platform supported by the module.
	 */
	fun platform(platform: UniversalPlatform) {
		register(listOf(platform))
	}

	/**
	 * Declares the modules of the universal hierarchy the module depends on. A library exposes them
	 * as an API, every other module keeps them as an implementation detail.
	 */
	fun dependsOn(vararg modules: UniversalModule) {
		dependencies.addAll(modules)

		configureModule(this)
	}

	/**
	 * Configures a source set of the module, such as `jsMain`.
	 */
	fun sourceSet(name: String, configuration: KotlinSourceSet.() -> Unit) {
		sourceSetConfigurations.add(name to configuration)

		configureModule(this)
	}

	/**
	 * Registers the platforms of the module and configures everything that depends on them.
	 */
	private fun register(platforms: List<UniversalPlatform>) {
		this.platforms.addAll(platforms)
		arePlatformsRegistered = true

		configureModule(this)
	}

	/**
	 * Fails when a property that must precede the platforms is declared after them.
	 */
	private fun checkPlatformsAreNotRegistered(property: String) {
		check(!arePlatformsRegistered) {
			"The $property of the universal module must be declared before its platforms, " +
				"because the Kotlin Multiplatform plugin creates the targets while the build script is evaluated."
		}
	}

	/**
	 * Marks the module dependencies as added.
	 */
	internal fun markDependenciesApplied() {
		areDependenciesApplied = true
	}

	/**
	 * Marks the given amount of source set configurations as applied.
	 */
	internal fun markSourceSetConfigurationsApplied(count: Int) {
		appliedSourceSetConfigurations = count
	}

	/**
	 * Registry entry of the module.
	 */
	internal val resolvedModule: UniversalModule
		get() = module ?: throw IllegalStateException(
			"The universal module of the project must be declared, for instance: universal { module = UniversalModule.commonSingleSource }."
		)

	/**
	 * Description of the module, falling back to the description of the registry entry.
	 */
	internal val resolvedDescription: String
		get() = description ?: resolvedModule.description
}
