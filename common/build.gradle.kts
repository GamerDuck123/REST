dependencies {
    compileOnly(libs.gson)
    compileOnly(libs.brigadier)
    // Only needed for annotations/compile-time
    compileOnly("org.spongepowered:mixin:0.8.5")

    // For annotation processor (validates your mixins at build time)
    annotationProcessor("org.spongepowered:mixin:0.8.5:processor")
    compileOnly("org.nanohttpd:nanohttpd:2.3.1")
}
neoForge {
    neoFormVersion = libs.versions.neoform.get()
}


java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(21))
}
