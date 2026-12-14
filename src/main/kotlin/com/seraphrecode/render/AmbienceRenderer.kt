package com.seraphrecode.render

import net.minecraft.client.MinecraftClient
import net.minecraft.client.render.*
import net.minecraft.client.util.math.MatrixStack

object AmbienceRenderer {
    fun renderSky(matrices: MatrixStack) {
        val mc = MinecraftClient.getInstance()
        val camera = mc.gameRenderer.camera
        matrices.push()
        matrices.translate(-camera.pos.x, -camera.pos.y, -camera.pos.z)
        val tessellator = Tessellator.getInstance()
        val buffer = tessellator.buffer
        RenderSystem.setShader(GameRenderer::getPositionColorProgram)
        RenderSystem.disableCull()
        RenderSystem.enableBlend()
        buffer.begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_COLOR)
        buffer.vertex(matrices.peek().positionMatrix, -1000.0, 1000.0, -1000.0).color(0, 150, 255, 100).next()
        buffer.vertex(matrices.peek().positionMatrix, -1000.0, 1000.0, 1000.0).color(0, 150, 255, 100).next()
        buffer.vertex(matrices.peek().positionMatrix, 1000.0, 1000.0, 1000.0).color(0, 150, 255, 100).next()
        buffer.vertex(matrices.peek().positionMatrix, 1000.0, 1000.0, -1000.0).color(0, 150, 255, 100).next()
        tessellator.draw()
        RenderSystem.enableCull()
        RenderSystem.disableBlend()
        matrices.pop()
    }
}
