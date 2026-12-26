package com.github.cookedchickenskyblock.noserverresourcespack.client

import com.github.cookedchickenskyblock.noserverresourcespack.config.Config
import net.minecraft.client.Minecraft
import net.minecraft.client.gui.components.Button
import net.minecraft.client.gui.screens.Screen
import net.minecraft.network.chat.Component

class ConfigScreen(private val parent: Screen) : Screen(
    Component.translatable("noserverresourcespack.config.title")
) {
    private lateinit var enabledButton: Button

    override fun init() {
        enabledButton = addRenderableWidget(
            Button.builder(enabledText()) {
                Config.enabled = !Config.enabled
                enabledButton.message = enabledText()
            }
                .bounds(width / 2 - 150, height / 2 - 12, 300, 20)
                .build()
        )

        addRenderableWidget(
            Button.builder(Component.translatable("gui.done")) {
                onClose()
            }
                .bounds(width / 2 - 100, height / 2 + 18, 200, 20)
                .build()
        )
    }

    override fun onClose() {
        Minecraft.getInstance().gui.setScreen(parent)
    }

    private fun enabledText(): Component = Component.translatable(
        "noserverresourcespack.config.enabled",
        Component.translatable(
            if (Config.enabled) {
                "noserverresourcespack.state.enabled"
            } else {
                "noserverresourcespack.state.disabled"
            }
        )
    )
}
