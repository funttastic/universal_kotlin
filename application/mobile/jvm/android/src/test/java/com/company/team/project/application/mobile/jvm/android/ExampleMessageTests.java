package com.company.team.project.application.mobile.jvm.android;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import java.util.Arrays;
import java.util.Set;
import java.util.TreeSet;

/**
 * Tests the hierarchy reused by the module.
 */
public class ExampleMessageTests {

	@Test
	public void shouldReuseTheCommonHierarchy() {
		Set<String> expected = new TreeSet<>(Arrays.asList(
			"com.company.team.project.common.single_source.common",
			"com.company.team.project.common.single_source.jvm",
			"com.company.team.project.common.multiple_sources.common",
			"com.company.team.project.common.multiple_sources.jvm",
			"com.company.team.project.library.single_source.common",
			"com.company.team.project.library.single_source.jvm",
			"com.company.team.project.library.multiple_sources.common",
			"com.company.team.project.library.multiple_sources.jvm",
			"com.company.team.project.application.mobile.jvm.android"
		));

		assertEquals(expected, new TreeSet<>(ExampleMessage.identifiers()));
	}

	@Test
	public void shouldPrintTheCompleteHierarchy() {
		String value = ExampleMessage.value();

		for (String identifier : ExampleMessage.identifiers()) {
			assertTrue(value.contains(identifier.replace("com.company.team.project.", "")));
		}
	}
}
