package dev.toolkin.registry;

import dev.toolkin.block.VitrinaBlock;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

public final class ToolkinBlocks {

    public static final Block VITRINA = new VitrinaBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .strength(2.0F)
                    .sound(SoundType.WOOD)
                    .noOcclusion()
    );

    public static void register() {

        net.minecraft.core.Registry.register(
                BuiltInRegistries.BLOCK,
                ResourceLocation.fromNamespaceAndPath("toolkin", "vitrina"),
                VITRINA
        );

        net.minecraft.core.Registry.register(
                BuiltInRegistries.ITEM,
                ResourceLocation.fromNamespaceAndPath("toolkin", "vitrina"),
                new BlockItem(VITRINA, new Item.Properties())
        );
    }

    private ToolkinBlocks() {}
}
