plugins {
	alias(libs.plugins.android.application)
	alias(libs.plugins.kotlin.compose)
	id("com.google.android.libraries.mapsplatform.secrets-gradle-plugin")
	id("com.google.devtools.ksp")
}

android {
	namespace = "pw.philainel.urfu"
	compileSdk {
		version = release(37)
	}

	defaultConfig {
		applicationId = "pw.philainel.urfu"
		minSdk = 33
		targetSdk = 37
		versionCode = 1
		versionName = "1.0"

		testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
	}

	buildTypes {
		release {
			optimization {
				enable = false
			}
		}
	}
	compileOptions {
		sourceCompatibility = JavaVersion.VERSION_11
		targetCompatibility = JavaVersion.VERSION_11
	}
	buildFeatures {
		compose = true
		buildConfig = true
	}
}

dependencies {
	implementation(platform(libs.androidx.compose.bom))
	implementation(project(":profile"))
	implementation(libs.androidx.material3)
	implementation(libs.androidx.room.common)
	implementation(libs.androidx.room.ktx)
	ksp("androidx.room:room-compiler:2.8.5")
	implementation(libs.retrofit)
	implementation(libs.retrofit.gson)
	implementation(libs.coil.compose)
	implementation(libs.coil.network.okhttp)
	implementation(libs.androidx.constraintlayout.compose)
	implementation(libs.androidx.navigation.compose)
	implementation(libs.androidx.compose.material.icons.core)
	implementation(libs.androidx.compose.material.icons.extended)
	implementation(libs.koin.androidx.compose)
	implementation(libs.androidx.activity.compose)
	implementation(libs.androidx.compose.material3)
	implementation(libs.androidx.compose.ui)
	implementation(libs.androidx.compose.ui.graphics)
	implementation(libs.androidx.compose.ui.tooling.preview)
	implementation(libs.androidx.core.ktx)
	implementation(libs.androidx.lifecycle.runtime.ktx)
	testImplementation(libs.junit)
	androidTestImplementation(platform(libs.androidx.compose.bom))
	androidTestImplementation(libs.androidx.compose.ui.test.junit4)
	androidTestImplementation(libs.androidx.espresso.core)
	androidTestImplementation(libs.androidx.junit)
	debugImplementation(libs.androidx.compose.ui.test.manifest)
	debugImplementation(libs.androidx.compose.ui.tooling)
}