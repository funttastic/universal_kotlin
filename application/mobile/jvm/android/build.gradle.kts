import com.company.team.project.universal.UniversalModule
import org.gradle.jvm.toolchain.JavaLanguageVersion

plugins {
	alias(libs.plugins.android.application)
	id("com.company.team.project.universal.project")
}

java {
	toolchain {
		languageVersion.set(JavaLanguageVersion.of(21))
	}
}

android {
	namespace = "com.company.team.project.application.mobile.jvm.android"
	compileSdk = 37

	defaultConfig {
		applicationId = "com.company.team.project.application.mobile.jvm.android"
		minSdk = 23
		targetSdk = 37
		versionCode = 1
		versionName = "0.0.1"
	}

	compileOptions {
		sourceCompatibility = JavaVersion.VERSION_21
		targetCompatibility = JavaVersion.VERSION_21
	}

	buildTypes {
		getByName("release") {
			isMinifyEnabled = false
		}
	}
}

dependencies {
	implementation(project(":common-core"))
	implementation(project(":common-single-source"))
	implementation(project(":common-multiple-sources"))
	implementation(project(":library-single-source"))
	implementation(project(":library-multiple-sources"))

	testImplementation("junit:junit:4.13.2")
}

tasks.register("universalVerify") {
	group = "verification"
	description = "Verifies the universal module ${UniversalModule.applicationMobileJvmAndroid.projectName}: its tests and its application package."

	dependsOn("assembleDebug")
	dependsOn("testDebugUnitTest")
}
