package com.ayccode.twilightechoes;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class ItemEchoPortal extends Item {

    public ItemEchoPortal() {
        setUnlocalizedName("echoPortal");
        setTextureName("minecraft:ender_pearl"); // temporary texture
        setMaxStackSize(1);
    }

    // Right click to dimension test
    @Override
    public ItemStack onItemRightClick(ItemStack stack, World world, EntityPlayer player) {
        if (!world.isRemote) {
            if (player.dimension == DimensionRegistry.DIMENSION_ID) {
                player.travelToDimension(0); // back to overworld
            } else {
                player.travelToDimension(DimensionRegistry.DIMENSION_ID);
            }
        }
        return stack;
    }
}
