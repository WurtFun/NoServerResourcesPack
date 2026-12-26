package com.github.cookedchickenskyblock.noserverresourcespack.mixin

import com.github.cookedchickenskyblock.noserverresourcespack.config.Config
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl
import net.minecraft.network.Connection
import net.minecraft.network.protocol.common.ClientboundResourcePackPushPacket
import net.minecraft.network.protocol.common.ServerboundResourcePackPacket
import org.spongepowered.asm.mixin.Final
import org.spongepowered.asm.mixin.Mixin
import org.spongepowered.asm.mixin.Shadow
import org.spongepowered.asm.mixin.injection.At
import org.spongepowered.asm.mixin.injection.Inject
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo

@Mixin(ClientCommonPacketListenerImpl::class)
abstract class MixinClientCommonPacketListenerImpl {
    @Shadow
    @Final
    private lateinit var connection: Connection

    @Inject(
        method = ["handleResourcePackPush"],
        at = [
            At(
                value = "INVOKE",
                target = "Lnet/minecraft/network/protocol/PacketUtils;ensureRunningOnSameThread(Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;Lnet/minecraft/network/PacketProcessor;)V",
                shift = At.Shift.AFTER
            )
        ],
        cancellable = true
    )
    private fun onResourcePack(
        packet: ClientboundResourcePackPushPacket,
        callback: CallbackInfo
    ) {
        // Disabled means vanilla behavior: do not cancel or send a synthetic status.
        if (!Config.enabled) return

        // Preserve the mod's intended behavior: do not download/apply the pack,
        // but tell the server that it was accepted and loaded successfully.
        connection.send(
            ServerboundResourcePackPacket(
                packet.id,
                ServerboundResourcePackPacket.Action.ACCEPTED
            )
        )
        connection.send(
            ServerboundResourcePackPacket(
                packet.id,
                ServerboundResourcePackPacket.Action.SUCCESSFULLY_LOADED
            )
        )
        callback.cancel()
    }
}
