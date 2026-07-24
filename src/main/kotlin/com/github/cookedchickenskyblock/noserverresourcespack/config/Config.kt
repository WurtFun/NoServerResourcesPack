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


    private val config = Properties()


    init {
        if (configFile.exists()) {
            configFile.reader().use {
                config.load(it)
            }
        } else {
            configFile.parentFile.mkdirs()
            configFile.createNewFile()
            save()
        }
    }


    var enabled: Boolean
        get() = config.getProperty("enabled")?.toBoolean() ?: true
        set(value) {
            config.setProperty("enabled", value.toString())
            save()
        }


    private fun save() {
        configFile.parentFile.mkdirs()

        configFile.outputStream().use {
            config.store(it, "NoServerResourcePack config")
        }
    }
}