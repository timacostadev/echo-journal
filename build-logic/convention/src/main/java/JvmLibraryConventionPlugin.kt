import com.acostim.echojournal.convention.configureKotlinJvm
import com.acostim.echojournal.convention.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies

class JvmLibraryConventionPlugin: Plugin<Project> {

    override fun apply(target: Project) {
        target.run {
            pluginManager.apply("org.jetbrains.kotlin.jvm")

            configureKotlinJvm()

            dependencies {
                "implementation"(project.libs.findLibrary("kotlinx.coroutines.core").get())
                "implementation"(project.libs.findLibrary("ktx.datetime").get())
            }
        }
    }
}