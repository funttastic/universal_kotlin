package com.company.team.project.common.core

import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * Tests the reuse of the common hierarchy.
 */
class UniversalExampleTests {

	@Test
	fun shouldDeclareItsOwnIdentifierWhenItHasNoParents() {
		val node = UniversalExampleNode("com.company.team.project.common.core")

		assertEquals(
			setOf("com.company.team.project.common.core"),
			node.exampleIdentifiers(),
		)
	}

	@Test
	fun shouldReuseTheHierarchyOfEveryParent() {
		val root = UniversalExampleNode("com.company.team.project.common.core")
		val target = UniversalExampleNode(
			exampleIdentifier = "com.company.team.project.common.core.jvm",
			parents = listOf(root),
		)
		val sourceSet = UniversalExampleNode(
			exampleIdentifier = "com.company.team.project.common.core.jvm.main",
			parents = listOf(root, target),
		)

		assertEquals(
			setOf(
				"com.company.team.project.common.core",
				"com.company.team.project.common.core.jvm",
				"com.company.team.project.common.core.jvm.main",
			),
			sourceSet.exampleIdentifiers(),
		)
	}

	@Test
	fun shouldKeepTheHierarchyOrderWithTheNodeLast() {
		val parent = UniversalExampleNode("com.company.team.project.parent")
		val node = UniversalExampleNode("com.company.team.project.node", parents = listOf(parent))

		assertEquals(
			listOf("com.company.team.project.parent", "com.company.team.project.node"),
			node.exampleIdentifiers().toList(),
		)
	}

	@Test
	fun shouldNotDuplicateSharedAncestors() {
		val shared = UniversalExampleNode("com.company.team.project.shared")
		val left = UniversalExampleNode("com.company.team.project.left", parents = listOf(shared))
		val right = UniversalExampleNode("com.company.team.project.right", parents = listOf(shared))
		val node = UniversalExampleNode("com.company.team.project.node", parents = listOf(left, right))

		assertEquals(
			setOf(
				"com.company.team.project.shared",
				"com.company.team.project.left",
				"com.company.team.project.right",
				"com.company.team.project.node",
			),
			node.exampleIdentifiers(),
		)
	}
}
