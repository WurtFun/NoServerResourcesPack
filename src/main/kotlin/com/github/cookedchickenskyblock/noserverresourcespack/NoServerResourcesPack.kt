package com.github.cookedchickenskyblock.noserverresourcespack

import net.fabricmc.api.ClientModInitializer
import org.slf4j.LoggerFactory

class NoServerResourcesPack : ClientModInitializer {
    override fun onInitializeClient() {
        LOGGER.info("NoServerResourcesPack initialized for Minecraft 26.3.")
    }

    companion object {
        private val LOGGER = LoggerFactory.getLogger("NoServerResourcesPack")
    }
}
