plugins {
    alias(libs.plugins.android.application) apply false
    // Not applied anywhere (AGP builds Kotlin itself); naming it here picks the Kotlin version.
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
}
