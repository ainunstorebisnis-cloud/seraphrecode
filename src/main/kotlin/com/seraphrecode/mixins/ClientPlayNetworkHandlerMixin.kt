package com.seraphrecode.mixins

import net.minecraft.client.network.ClientPlayNetworkHandler
import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket
import org.spongepowered.asm.mixin.Mixin
import org.spongepowered.asm.mixin.injection.At
import org.spongepowered.asm.mixin.injection.Inject
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo

@Mixin(ClientPlayNetworkHandler::class)
class ClientPlayNetworkHandlerMixin {
    @Inject(method = ["onEntityVelocityUpdate"], at = [At("HEAD")], cancellable = true)
    fun onVelocityPacket(packet: EntityVelocityUpdateS2CPacket, ci: CallbackInfo) {
        val mc = net.minecraft.client.MinecraftClient.getInstance()
        if (packet.id == mc.player?.id) {
            ci.cancel()
        }
    }
}
