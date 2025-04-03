plugins {
    alias(libs.plugins.echojournal.android.library.compose)
}

android {
    namespace = "com.acostim.echojournal.core.presentation"
}

dependencies {
    implementation(projects.core.domain)
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.lifecycle.runtime.compose)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    implementation(libs.androidx.material.icons.extended)
    implementation(libs.androidx.core.ktx)
    implementation(libs.kotlinx.serialization.json)
    implementation(libs.material)
}