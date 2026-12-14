package com.seraphrecode.modules

import net.minecraft.block.Blocks
import net.minecraft.client.MinecraftClient
import net.minecraft.util.math.BlockPos
import net.minecraft.util.math.ChunkPos

object ChunkScanner {
    data class FoundChunk(val pos: ChunkPos, val type: String)
    val foundChunks = mutableMapOf<ChunkPos, FoundChunk>()

    fun scanChunk(cx: Int, cz: Int) {
        val mc = MinecraftClient.getInstance()
        val world = mc.world ?: return
        if (!world.isChunkLoaded(cx, cz)) return
        val chunk = world.getChunk(cx, cz)
        var type = ""
        for (y in -60..64) {
            for (x in 0..15) {
                for (z in 0..15) {
                    val block = chunk.getBlockState(BlockPos(x, y, z)).block
                    if (block == Blocks.CHEST || block == Blocks.BARREL || block == Blocks.TRAPPED_CHEST) {
                        type = "Chest"
                    }
                    if (block == Blocks.FURNACE || block == Blocks.BLAST_FURNACE) {
                        type = "Furnace"
                    }
                }
            }
        }
        if (type.isNotEmpty()) {
            foundChunks[ChunkPos(cx, cz)] = FoundChunk(ChunkPos(cx, cz), type)
        }
    }
}
