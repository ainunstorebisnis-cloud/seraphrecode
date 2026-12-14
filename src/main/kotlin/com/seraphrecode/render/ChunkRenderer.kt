package com.seraphrecode.render

import com.seraphrecode.modules.ChunkScanner
import net.minecraft.client.MinecraftClient
import net.minecraft.client.render.*
import net.minecraft.client.util.math.MatrixStack
import net.minecraft.util.math.Box
import org.lwjgl.opengl.GL11
import java.awt.Color

object ChunkRenderer {
    fun render(matrices: MatrixStack, tickDelta: Float) {
        val mc = MinecraftClient.getInstance()
        val camera = mc.gameRenderer.camera
        val time = (System.currentTimeMillis() % 2000L) / 2000f

        matrices.push()
        matrices.translate(-camera.pos.x, -camera.pos.y, -camera.pos.z)
        
        RenderSystem.disableDepthTest()
        RenderSystem.enableBlend()
        RenderSystem.defaultBlendFunc()
        RenderSystem.setShader(GameRenderer::getPositionColorProgram)

        for (found in ChunkScanner.foundChunks.values) {
            val x = found.pos.startX.toDouble()
            val z = found.pos.startZ.toDouble()
            val minY = 0.0
            val maxY = 64.0
            val box = Box(x, minY, z, x + 16, maxY, z + 16)
            val r = 255
            val g = (255 * (1f - time)).toInt()
            val b = 0
            WorldRenderer.drawBox(matrices, Tessellator.getInstance().buffer, box, r, g, b, 0.5f)
        }
        RenderSystem.disableBlend()
        RenderSystem.enableDepthTest()
        matrices.pop()
    }
}
