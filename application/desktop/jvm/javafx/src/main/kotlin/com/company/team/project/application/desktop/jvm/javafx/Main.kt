package com.company.team.project.application.desktop.jvm.javafx

import javafx.application.Application

/**
 * Entry point of the desktop application.
 *
 * The entry point does not extend [Application], so the JavaFX runtime is not required on the module
 * path when the application starts.
 */
fun main() {
	Application.launch(UniversalApplication::class.java)
}
