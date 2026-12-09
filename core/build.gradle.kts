plugins {
    id("hurricane.java-conventions")
    // Lets the Fabric and NeoForge mod source sets pull this module in without applying Loom to it.
    id("dev.architectury.loom-companion")
}

dependencies {
    compileOnly(libs.geyser.api)
    compileOnly(libs.floodgate.api)
    testImplementation(platform(libs.junit.bom))
    testImplementation(libs.junit.jupiter)
    testImplementation(libs.mockito)
    testRuntimeOnly(libs.junit.platform.launcher)
}
