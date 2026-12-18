package com.company.team.project.application.mobile.jvm.android;

import com.company.team.project.common.core.OutputType;
import com.company.team.project.common.core.PrettyPrinterKt;

import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Message of the universal hierarchy reused by the module.
 *
 * The hierarchy comes from the Kotlin libraries of the project, consumed through their JVM artifacts.
 */
final class ExampleMessage {

	static final String IDENTIFIER = MainActivity.class.getPackage().getName();

	private ExampleMessage() {
	}

	static Set<String> identifiers() {
		Set<String> identifiers = new LinkedHashSet<>();

		identifiers.addAll(
			com.company.team.project.library.single_source.jvm.ExampleKt.exampleFunction()
		);
		identifiers.addAll(
			com.company.team.project.library.multiple_sources.jvm.ExampleKt.exampleFunction()
		);
		identifiers.add(IDENTIFIER);

		return identifiers;
	}

	static String value() {
		return PrettyPrinterKt.formatOutput(identifiers(), OutputType.BROWSER, 0);
	}
}
