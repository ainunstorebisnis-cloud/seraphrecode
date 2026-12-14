package com.seraphrecode

import com.seraphrecode.modules.ModuleManager
import net.minecraft.client.gui.DrawContext
import net.minecraft.client.gui.screen.Screen
import net.minecraft.text.Text
import net.minecraft.client.gui.widget.ButtonWidget

class SeraphScreen : Screen(Text.literal("SeraphRecode")) {
    override fun init() {
        var y = 40
        val modules = ModuleManager.getModules()
        for (module in modules) {
            val btn = ButtonWidget.builder(Text.literal("${module.name}: ${if (module.isEnabled) "ON" else "OFF"}")) {
                module.toggle()
                clearAndInit()
            }.dimensions(width / 2 - 100, y, 200, 20).build()
            addDrawableChild(btn)
            y += 25
        }
    }

    override fun render(context: DrawContext, mouseX: Int, mouseY: Int, delta: Float) {
        renderBackground(context, mouseX, mouseY, delta)
        context.drawCenteredTextWithShadow(textRenderer, "§bSeraphRecode Client", width / 2, 15, 0xFFFFFF)
        super.render(context, mouseX, mouseY, delta)
    }
}
