package com.seraphrecode.modules

import net.minecraft.client.MinecraftClient
import net.minecraft.item.Items

class AutoTotem : Module("AutoTotem") {
    override fun onTick() {
        val mc = MinecraftClient.getInstance()
        val player = mc.player ?: return
        if (player.offHandStack.item == Items.TOTEM_OF_UNDYING) return
        for (i in 0 until 36) {
            val stack = player.inventory.getStack(i)
            if (stack.item == Items.TOTEM_OF_UNDYING) {
                mc.interactionManager?.clickSlot(player.playerScreenHandler.syncId, i, 40, net.minecraft.screen.slot.SlotActionType.SWAP, player)
                break
            }
        }
    }
}
