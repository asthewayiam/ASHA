// Top-level build file — ASHA Copilot
plugins {
    id("com.android.application") version "8.7.3" apply false
    id("org.jetbrains.kotlin.android") version "1.9.24" apply false
    id("org.jetbrains.kotlin.kapt") version "1.9.24" apply false
}

task("clean", Delete::class) {
    delete(rootProject.buildDir)
}

allprojects {
    layout.buildDirectory.set(file("C:/temp/asha_build/${project.name}"))
}
