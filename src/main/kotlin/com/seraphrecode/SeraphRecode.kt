package com.seraphrecode

import com.seraphrecode.modules.ModuleManager
import com.seraphrecode.render.AmbienceRenderer
import com.seraphrecode.render.ChunkRenderer
import net.fabricmc.api.ClientModInitializer
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper
import net.minecraft.client.option.KeyBinding
import net.minecraft.client.util.InputUtil
import org.lwjgl.glfw.GLFW

object SeraphRecode : ClientModInitializer {
    private lateinit var openGuiKey: KeyBinding

    override fun onInitializeClient() {
        openGuiKey = KeyBindingHelper.registerKeyBinding(
            KeyBinding("key.seraphrecode.gui", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, "category.seraphrecode")
        )

        ClientTickEvents.END_CLIENT_TICK.register { client ->
            if (openGuiKey.wasPressed()) {
                client.setScreen(SeraphScreen())
            }
            if (client.player != null && client.world != null) {
                ModuleManager.tick()
                if (client.world!!.time % 20L == 0L) {
                    val cp = client.player!!.chunkPos
                    com.seraphrecode.modules.ChunkScanner.scanChunk(cp.x, cp.z)
                }
            }
        }
    }
}
