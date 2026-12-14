package com.seraphrecode.modules

import net.minecraft.client.MinecraftClient

class Velocity : Module("Velocity") {
    override fun onTick() {
        val player = MinecraftClient.getInstance().player ?: return
        if (player.hurtTime > 0) {
            player.velocity = player.velocity.multiply(0.0, 1.0, 0.0)
        }
    }
}
