package com.company.team.project.application.backend.jvm.spring_boot.controller

import com.company.team.project.application.backend.jvm.spring_boot.exampleFunction
import com.company.team.project.common.core.OutputType
import com.company.team.project.common.core.formatHtmlDocument
import com.company.team.project.common.core.formatOutput
import org.springframework.http.MediaType
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.CrossOrigin
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

/**
 * Serves the message of the universal hierarchy.
 */
@RestController
@CrossOrigin(origins = ["*"])
@RequestMapping("/example")
class ExampleController {

	/**
	 * Returns the message as a complete responsive HTML document.
	 */
	@GetMapping("exampleMethod", produces = [MediaType.TEXT_HTML_VALUE])
	fun exampleMethod(): ResponseEntity<String> {
		val content = formatOutput(exampleFunction(), OutputType.BROWSER)

		return ResponseEntity.ok(formatHtmlDocument(content, "Universal Kotlin — Backend"))
	}
}
