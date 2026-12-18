package com.company.team.project.universal

import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

/**
 * Tests that the registry of the modules matches the project on disk and that the hierarchy is
 * consistent.
 */
class UniversalModuleTests {

	/**
	 * Root folder of the universal project, which contains this build.
	 */
	private val projectDirectory: File = File("../..").canonicalFile

	@Test
	fun shouldDeclareTheParentOfEveryModuleBeforeTheModule() {
		UniversalModule.entries.forEach { module ->
			val parent = module.parent ?: return@forEach

			assertTrue(
				UniversalModule.entries.indexOf(parent) < UniversalModule.entries.indexOf(module),
				"The parent \"${parent.name}\" of \"${module.name}\" must be declared before it.",
			)
		}
	}

	@Test
	fun shouldDeclareABuildScriptForEveryLeafModule() {
		UniversalModule.leaves.forEach { module ->
			val buildScript = File(projectDirectory, "${module.relativePath}/build.gradle.kts")

			assertTrue(
				buildScript.isFile,
				"The module \"${module.name}\" must declare the build script \"${buildScript.path}\".",
			)
		}
	}

	@Test
	fun shouldDeclareTheRegistryEntryOfEveryLeafModule() {
		UniversalModule.leaves.forEach { module ->
			val buildScript = File(projectDirectory, "${module.relativePath}/build.gradle.kts")

			assertTrue(
				buildScript.readText().contains(module.name),
				"The build script of \"${module.name}\" must declare its registry entry.",
			)
		}
	}

	@Test
	fun shouldDeclareAModuleForEveryBuildScriptOfTheProject() {
		val buildScripts = projectDirectory.walkTopDown()
			.filter { file -> file.name == "build.gradle.kts" }
			.filter { file -> file.parentFile.toRelativeString(projectDirectory).isNotEmpty() }
			.filterNot { file -> file.parentFile.toRelativeString(projectDirectory).startsWith("build-logic") }
			.filterNot { file -> file.parentFile.toRelativeString(projectDirectory).startsWith("build") }
			.map { file -> file.parentFile }
			.toList()

		buildScripts.forEach { directory ->
			val relativePath = directory.toRelativeString(projectDirectory)

			assertNotNull(
				UniversalModule.getByRelativePath(relativePath),
				"The build script of \"$relativePath\" must belong to a module of the registry.",
			)
		}
	}

	@Test
	fun shouldGiveEveryModuleAUniqueProjectName() {
		val projectNames = UniversalModule.entries.map { module -> module.projectName }

		assertEquals(projectNames.size, projectNames.distinct().size, "Every module must have a unique project name.")
	}

	@Test
	fun shouldDeriveTheProjectNameFromTheFolderHierarchy() {
		assertEquals(
			"common-single-source",
			UniversalModule.commonSingleSource.projectName,
		)
		assertEquals(
			":application-browser-webassembly-wasm-js",
			UniversalModule.applicationBrowserWebassemblyWasmJs.projectPath,
		)
		assertEquals(
			"Common → Single Source",
			UniversalModule.commonSingleSource.title,
		)
	}

	@Test
	fun shouldDeclareTheAncestorsOfEveryModuleFromTheClosestParentToTheRoot() {
		assertEquals(
			listOf(
				UniversalModule.application,
				UniversalModule.root,
			),
			UniversalModule.applicationTerminal.ancestors,
		)
	}

	@Test
	fun shouldDeclareEveryGroupingWithChildren() {
		UniversalModule.entries.forEach { module ->
			assertEquals(module.isLeaf, module.children.isEmpty())
		}
	}
}
