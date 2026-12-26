package com.github.cookedchickenskyblock.noserverresourcespack.config

import net.fabricmc.loader.api.FabricLoader
import java.util.Properties

/** Persistent client-side settings for NoServerResourcesPack. */
object Config {
    private val configFile = FabricLoader.getInstance()
        .configDir
        .resolve("noserverresourcespack")
        .resolve("noserverresourcespack.properties")
        .toFile()

    // Keep this property initialized before init{}; save() uses it while creating the first config file.
    private val properties = Properties()

    init {
        configFile.parentFile.mkdirs()

        if (configFile.isFile) {
            configFile.reader(Charsets.UTF_8).use { reader -> properties.load(reader) }
        } else {
            save()
        }
    }

    /**
     * When true, skip the server's resource-pack download/load path and report
     * ACCEPTED followed by SUCCESSFULLY_LOADED to the server.
     * When false, let Minecraft handle the packet normally.
     */
    var enabled: Boolean
        get() = properties.getProperty(KEY_ENABLED)?.toBooleanStrictOrNull() ?: true
        set(value) {
            properties.setProperty(KEY_ENABLED, value.toString())
            save()
        }

    private fun save() {
        configFile.parentFile.mkdirs()
        configFile.outputStream().use { output ->
            properties.store(output, "NoServerResourcesPack configuration")
        }
    }

    private const val KEY_ENABLED = "enabled"
}
