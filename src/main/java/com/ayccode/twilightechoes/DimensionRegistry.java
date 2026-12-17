package com.ayccode.twilightechoes;

import net.minecraftforge.common.DimensionManager;

public class DimensionRegistry {

    public static final int DIMENSION_ID = 69; // change if it conflicts

    public static void register() {
        DimensionManager.registerProviderType(DIMENSION_ID, WorldProviderEcho.class, false);
        DimensionManager.registerDimension(DIMENSION_ID, DIMENSION_ID);
    }
}
