package com.seraphrecode.modules

import net.minecraft.client.MinecraftClient
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket

class AntiCheatBypass : Module("Bypass") {
    private var tickCounter = 0
    override fun onTick() {
        val mc = MinecraftClient.getInstance()
        val player = mc.player ?: return
        val netHandler = mc.networkHandler ?: return
        tickCounter++
        if (tickCounter % 3 == 0) {
            val x = Math.round(player.x * 100.0) / 100.0
            val y = player.y
            val z = Math.round(player.z * 100.0) / 100.0
            netHandler.sendPacket(PlayerMoveC2SPacket.Full(x, y, z, player.yaw, player.pitch, player.isOnGround))
        }
        if (player.yaw - player.prevYaw > 30f) {
            player.yaw = player.prevYaw + 30f
        }
    }
}
