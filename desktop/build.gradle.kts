plugins {
    kotlin("jvm")
    id("org.jetbrains.compose")
    id("org.jetbrains.kotlin.plugin.compose")
}

dependencies {
    implementation(project(":core"))
    implementation(compose.desktop.currentOs)
    implementation("org.jetbrains.compose.material3:material3:1.7.1")
}

kotlin {
    jvmToolchain(17)
}

compose.desktop {
    application {
        mainClass = "pro.clownclient.desktop.MainKt"
        nativeDistributions {
            targetFormats(org.jetbrains.compose.desktop.application.dsl.TargetFormat.Exe)
            packageName = "ClownClient"
            packageVersion = "1.0.0"
            description = "ClownClient Minecraft Java launcher"
            vendor = "ClownClient"
            windows {
                menuGroup = "ClownClient"
                upgradeUuid = "8d5f42a1-1d7b-4f88-9d4a-5b2a6c1f7e30"
            }
        }
    }
}
