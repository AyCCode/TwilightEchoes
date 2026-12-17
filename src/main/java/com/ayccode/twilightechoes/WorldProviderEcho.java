package com.ayccode.twilightechoes;

import net.minecraft.world.WorldProvider;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.ChunkProviderGenerate;

public class WorldProviderEcho extends WorldProvider {

    @Override
    public String getDimensionName() {
        return "Echo";
    }

    @Override
    public IChunkProvider createChunkGenerator() {
        return new ChunkProviderGenerate(worldObj, worldObj.getSeed(), false);
    }

    @Override
    public boolean canRespawnHere() {
        return false;
    }
}
