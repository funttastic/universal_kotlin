package com.company.team.project.application.browser.js.spa.react

import com.company.team.project.common.core.universalBasePackage
import react.FC
import react.Key
import react.Props
import react.dom.html.ReactHTML.div
import react.dom.html.ReactHTML.h1
import react.dom.html.ReactHTML.h2
import react.dom.html.ReactHTML.header
import react.dom.html.ReactHTML.li
import react.dom.html.ReactHTML.p
import react.dom.html.ReactHTML.section
import react.dom.html.ReactHTML.ul
import web.cssom.ClassName

/**
 * Root component of the single page application: renders the hierarchy reused by the module with the
 * same markup and style sheet used by every browser output of the universal project.
 */
val RootComponent = FC<Props> {
	div {
		className = ClassName("universal-example")

		header {
			className = ClassName("universal-example__header")

			h1 {
				className = ClassName("universal-example__title")
				+"Universal Kotlin"
			}

			p {
				className = ClassName("universal-example__subtitle")
				+"One language to rule them all!"
			}
		}

		section {
			className = ClassName("universal-example__section")

			h2 {
				className = ClassName("universal-example__section-title")
				+"Modules"
			}

			ul {
				className = ClassName("universal-example__entries")

				exampleFunction()
					.map { identifier -> identifier.removePrefix(universalBasePackage) }
					.sorted()
					.forEach { entry ->
						li {
							key = Key(entry)
							className = ClassName("universal-example__entry")
							+entry
						}
					}
			}
		}
	}
}
