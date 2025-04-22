plugins {
    alias(libs.plugins.echojournal.android.feature.ui)
}

android {
    namespace = "com.acostim.echojournal.features.widget"
}

dependencies {
    implementation(projects.core.domain)
    implementation(projects.core.presentation)

    implementation(libs.androidx.glance)
    implementation(libs.androidx.glance.appwidget)
    implementation(libs.androidx.glance.material3)
    implementation(libs.androidx.glance.appwidget.preview)
    implementation(libs.androidx.glance.preview)
}