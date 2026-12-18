package com.company.team.project.application.backend.jvm.spring_boot

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

/**
 * Spring Boot application serving the hierarchy reused by the module.
 */
@SpringBootApplication
class UniversalApplication

/**
 * Entry point of the backend application.
 */
fun main(arguments: Array<String>) {
	runApplication<UniversalApplication>(*arguments)
}
