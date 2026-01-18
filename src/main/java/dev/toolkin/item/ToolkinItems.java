package dev.toolkin.item;

import dev.toolkin.Toolkin;
import dev.toolkin.block.ToolkinBlocks;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;

public class ToolkinItems {

    public static Item VITRINA;

    public static void register() {
        VITRINA = net.minecraft.core.Registry.register(
                BuiltInRegistries.ITEM,
                ResourceLocation.fromNamespaceAndPath(Toolkin.MOD_ID, "vitrina"),
                new BlockItem(
                        ToolkinBlocks.VITRINA,
                        new Item.Properties()
                )
        );
    }
}
