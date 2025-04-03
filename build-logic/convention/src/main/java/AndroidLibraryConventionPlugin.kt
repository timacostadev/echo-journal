import com.android.build.api.dsl.LibraryExtension
import com.acostim.echojournal.convention.ExtensionType
import com.acostim.echojournal.convention.configureBuildTypes
import com.acostim.echojournal.convention.configureKotlinAndroid
import com.acostim.echojournal.convention.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.kotlin

class AndroidLibraryConventionPlugin : Plugin<Project> {

    override fun apply(target: Project) {
        target.run {
            pluginManager.run {
                apply("com.android.library")
                apply("org.jetbrains.kotlin.android")
            }

            extensions.configure<LibraryExtension> {
                configureKotlinAndroid(this)

                configureBuildTypes(
                    commonExtension = this,
                    extensionType = ExtensionType.LIBRARY
                )

                defaultConfig {
                    testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
                    consumerProguardFiles("consumer-rules.pro")
                }
            }

            dependencies {
                "implementation"(project.libs.findLibrary("kotlinx.coroutines.core").get())
                "implementation"(project.libs.findLibrary("ktx.datetime").get())
                "testImplementation"(kotlin("test"))
            }
        }
    }
}