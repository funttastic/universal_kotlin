plugins {
	alias(libs.plugins.kotlin.jvm)
	`java-gradle-plugin`
}

group = "com.company.team.project"
version = "0.0.1"

kotlin {
	jvmToolchain(21)
}

dependencies {
	testImplementation(libs.kotlin.test)
}

gradlePlugin {
	plugins {
		register("universalRoot") {
			id = "com.company.team.project.universal.root"
			implementationClass = "com.company.team.project.universal.plugin.UniversalRootPlugin"
		}

		register("universalProject") {
			id = "com.company.team.project.universal.project"
			implementationClass = "com.company.team.project.universal.plugin.UniversalProjectPlugin"
		}
	}
}

tasks.withType<Test>().configureEach {
	useJUnitPlatform()
}
