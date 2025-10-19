// Top-level build file where you can add configuration options common to all sub-projects/modules.

plugins {
    // 1. Android Application (AGP) - Usando el ID
    id("com.android.application") version "8.9.1" apply false

    // 2. Kotlin Android - Usando el ID
    id("org.jetbrains.kotlin.android") version "2.2.0" apply false

    // 3. Kotlin Compose - Reemplaza el alias por el ID con una versión conocida
    id("org.jetbrains.kotlin.plugin.compose") version "2.2.0" apply false

    // **Asegúrate de que no haya otros plugins duplicados o con alias aquí.**
}