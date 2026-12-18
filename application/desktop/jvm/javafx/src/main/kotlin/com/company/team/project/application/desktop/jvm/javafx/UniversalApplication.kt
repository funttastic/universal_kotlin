package com.company.team.project.application.desktop.jvm.javafx

import javafx.application.Application
import javafx.geometry.Insets
import javafx.geometry.Pos
import javafx.scene.Scene
import javafx.scene.control.Label
import javafx.scene.layout.VBox
import javafx.scene.text.Font
import javafx.stage.Stage

/**
 * Window of the desktop application, showing the hierarchy reused by the module.
 */
class UniversalApplication : Application() {

	override fun start(stage: Stage) {
		val title = Label("Universal Kotlin")
		title.font = Font.font(title.font.family, 28.0)

		val subtitle = Label("One language to rule them all!")

		val entries = Label(exampleValue)
		entries.font = Font.font("monospace", 14.0)
		entries.isWrapText = true

		val layout = VBox(title, subtitle, entries)
		layout.alignment = Pos.CENTER
		layout.spacing = 16.0
		layout.padding = Insets(24.0)
		layout.style = "-fx-background-color: #06080c;"

		listOf(title, subtitle, entries).forEach { label ->
			label.style = "-fx-text-fill: #f4f7fb; -fx-alignment: center;"
		}

		stage.title = "Universal Kotlin — Desktop"
		stage.scene = Scene(layout, 720.0, 480.0)
		stage.show()
	}
}
