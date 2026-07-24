package com.github.cookedchickenskyblock.noserverresourcespack.config

import net.fabricmc.loader.api.FabricLoader
import java.io.File
import java.util.*

object Config {

    private val configDir =
        FabricLoader.getInstance()
            .configDir
            .resolve("noserverresourcespack")
            .toFile()

    private val configFile =
        configDir.resolve("noserverresourcespack.properties")

    private val config = Properties().apply {
        if (configFile.exists()) {
            configFile.reader().use(::load)
        } else {
            configFile.parentFile.mkdirs()
            configFile.createNewFile()
            save()
        }
    }


    var enabled: Boolean
        get() = get("enabled")?.toBoolean() ?: true
        set(value) = set("enabled", value.toString())


    private fun get(key: String): String? =
        config.getProperty(key)


    private fun set(key: String, value: String) {
        config.setProperty(key, value)
        save()
    }


    private fun save() {
        configFile.parentFile.mkdirs()
        configFile.outputStream().use {
            config.store(it, "NoServerResourcePack config")
        }
    }
}