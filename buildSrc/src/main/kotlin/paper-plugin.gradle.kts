plugins {
    id("root-plugin")

    id("io.papermc.paperweight.userdev")
    id("com.gradleup.shadow")
}

repositories {
    maven("https://repo.papermc.io/repository/maven-public/")
    maven("https://libraries.minecraft.net")
}