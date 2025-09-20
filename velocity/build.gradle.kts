dependencies {
    compileOnly(libs.brigadier)

    compileOnly("com.velocitypowered:velocity-api:3.4.0-SNAPSHOT")
    annotationProcessor("com.velocitypowered:velocity-api:3.4.0-SNAPSHOT")

    implementation("org.nanohttpd:nanohttpd:2.3.1")
}

modrinth {
    uploadFile.set(tasks.jar)
}
tasks.shadowJar {
    archiveClassifier.set("dev")

    dependencies {
        include(dependency("org.nanohttpd:nanohttpd:2.3.1"))
    }

    mergeServiceFiles()
}


tasks.register<Copy>("copyCommonSources") {
    from("$rootDir/common/src/main/java") {
        exclude("me/gamerduck/rest/endpoints")
        into("common/java")
    }
    from("$rootDir/common/src/main/resources") {
        exclude("META-INF/**")
        exclude("rest.accesswidener")
        exclude("rest.mixins.json")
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

//tasks {
//    processResources {
//        dependsOn("copyCommonSources")
//        val props = mapOf(
//            "name" to rootProject.name,
//            "group" to project.group,
//            "version" to project.version,
//            "description" to project.property("description") as String,
//            "apiVersion" to libs.versions.minecraft.get()
//        )
//
//        from("src/main/templates") {
//            listOf(
//                "paper-plugin.yml",
//            ).forEach {
//                filesMatching(it) {
//                    expand(props)
//                }
//            }
//        }
//        into(layout.buildDirectory.dir("src/main/resources"))
//    }
//}