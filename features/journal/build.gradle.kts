plugins {
    alias(libs.plugins.echojournal.android.feature.ui)
}

android {
    namespace = "com.acostim.echojournal.features.journal"
}

dependencies {
    implementation(projects.core.domain)
    implementation(projects.core.presentation)
}