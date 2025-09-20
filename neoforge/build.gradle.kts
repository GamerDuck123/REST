import net.neoforged.nfrtgradle.CreateMinecraftArtifacts

dependencies {
    implementation("org.nanohttpd:nanohttpd:2.3.1")
}

neoForge {
    version = libs.versions.neo.get()

    parchment {
        mappingsVersion = libs.versions.parchment.mappings.get()
        minecraftVersion = libs.versions.minecraft.get()
    }

    mods {
        create(project.property("modid").toString()) {
            sourceSet(sourceSets.main.get())
        }
    }
}

tasks.named<Jar>("jar") {
    from(configurations.runtimeClasspath.get().filter { it.name.contains("nanohttpd") }.map { zipTree(it) })
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
}

modrinth {
    uploadFile.set(tasks.jar)
}

val localRuntime: Configuration by configurations.creating
configurations {
    runtimeClasspath.get().extendsFrom(localRuntime)
}


tasks.register<Copy>("copyCommonSources") {
    from("$rootDir/common/src/main/java") {
        into("common/java")
    }
    from("$rootDir/common/src/main/resources") {
        into("common/resources")
    }

    into("${layout.buildDirectory}/generated/sources")
}

sourceSets {
    main {
        java {
            srcDir("${layout.buildDirectory}/generated/sources/common/java")
        }
        resources {
            srcDir("${layout.buildDirectory}/generated/sources/common/resources")
        }
    }
}

tasks.named<JavaCompile>("compileJava") {
    dependsOn("copyCommonSources")
}

tasks.named<CreateMinecraftArtifacts>("createMinecraftArtifacts") {
    dependsOn("copyCommonSources")
}


tasks {
    processResources {
        dependsOn("copyCommonSources")
        val props = mapOf(
            "minecraft_version" to libs.versions.minecraft.get(),
            "minecraftVersionRange" to "[${libs.versions.minecraft.get()}]",
            "neo_version" to libs.versions.neo.get(),
            "mod_id" to rootProject.property("modid"),
            "mod_name" to rootProject.property("name"),
            "mod_license" to project.property("license"),
            "mod_version" to project.property("version").toString().replace("v", ""),
            "mod_author" to project.property("author"),
            "mod_description" to project.property("description")
        )

        from("src/main/templates") {
            listOf(
                "META-INF/neoforge.mods.toml",
            ).forEach {
                filesMatching(it) {
                    expand(props)
                }
            }
        }
        into(layout.buildDirectory.dir("src/main/resources"))
    }
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8" // Use the UTF-8 charset for Java compilation
}

idea {
    module {
        isDownloadSources = true
        isDownloadJavadoc = true
    }
}