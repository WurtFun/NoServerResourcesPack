plugins {
    id("net.fabricmc.fabric-loom") version "1.17.21"
    id("org.jetbrains.kotlin.jvm") version "2.5.0"
}

val minecraftVersion = providers.gradleProperty("minecraft_version").get()
val modVersion = providers.gradleProperty("mod_version").get()
val modId = providers.gradleProperty("mod_id").get()
val modGroup = providers.gradleProperty("mod_group").get()
val loaderVersion = providers.gradleProperty("loader_version").get()
val fabricKotlinVersion = providers.gradleProperty("fabric_kotlin_version").get()
val modMenuVersion = providers.gradleProperty("modmenu_version").get()

version = "$modVersion+$minecraftVersion"
group = modGroup

base {
    archivesName.set(modId)
}

repositories {
    maven("https://maven.fabricmc.net/")
    maven("https://maven.terraformersmc.com/")
    mavenCentral()
}

dependencies {
    // Minecraft 26.3 uses the non-obfuscated game distribution, so no mappings dependency is needed.
    "minecraft"("com.mojang:minecraft:$minecraftVersion")

    implementation("net.fabricmc:fabric-loader:$loaderVersion")
    implementation("net.fabricmc:fabric-language-kotlin:$fabricKotlinVersion")

    // Compile against Mod Menu and include it in the development runtime.
    // It remains optional for end users because it is only declared as a suggestion in fabric.mod.json.
    implementation("com.terraformersmc:modmenu:$modMenuVersion")
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(25))
    withSourcesJar()
}

kotlin {
    jvmToolchain(25)
}

tasks.processResources {
    val metadata = mapOf("version" to project.version.toString())
    inputs.properties(metadata)

    filesMatching("fabric.mod.json") {
        expand(metadata)
    }
}

tasks.jar {
    from("LICENSE") {
        rename { "${it}_${modId}" }
    }
}
