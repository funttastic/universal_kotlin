package com.company.team.project.common.core

/**
 * A node of the universal hierarchy.
 *
 * Every module, every target and every source set of the project is a node: it has its own
 * [exampleIdentifier] and it reuses, through [exampleIdentifiers], the identifiers of every node
 * below it in the hierarchy. An application is therefore able to report the complete chain of
 * modules and platforms that compose it without repeating the chain.
 */
interface UniversalExample {

	/**
	 * Identifier of the node, in the package form, for instance
	 * `com.company.team.project.common.single_source.jvm`.
	 */
	val exampleIdentifier: String

	/**
	 * Identifiers of the node and of every node it reuses, in hierarchy order: the identifiers of
	 * the parents come first and the identifier of the node comes last.
	 */
	fun exampleIdentifiers(): Set<String>
}

/**
 * Base class shared by the nodes of the universal hierarchy.
 *
 * A node only declares its own [exampleIdentifier] and the [parents] it reuses, so every upper level
 * of the hierarchy reuses the hierarchy of the lower levels instead of rebuilding it.
 */
open class UniversalExampleNode(
	override val exampleIdentifier: String,
	private val parents: List<UniversalExample> = emptyList(),
) : UniversalExample {

	/**
	 * Reuses the hierarchy of the parents and appends the identifier of this node.
	 */
	override fun exampleIdentifiers(): Set<String> = buildSet {
		parents.forEach { parent -> addAll(parent.exampleIdentifiers()) }
		add(exampleIdentifier)
	}
}
