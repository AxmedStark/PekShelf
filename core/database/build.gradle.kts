plugins {
    alias(libs.plugins.pek.android.library)
    alias(libs.plugins.pek.android.hilt)
    alias(libs.plugins.pek.android.room)
}

android {
    namespace = "az.pekstudios.pekshelf.core.database"
}

dependencies {
    testImplementation(projects.platform.testing)
    testImplementation(libs.robolectric)
    testImplementation(libs.androidx.test.core)
}
