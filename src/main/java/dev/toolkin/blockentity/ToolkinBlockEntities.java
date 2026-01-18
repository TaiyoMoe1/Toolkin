package dev.toolkin.blockentity;

import dev.toolkin.Toolkin;
import dev.toolkin.block.ToolkinBlocks;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class ToolkinBlockEntities {

    public static BlockEntityType<VitrinaBlockEntity> VITRINA;

    public static void register() {
        VITRINA = net.minecraft.core.Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(Toolkin.MOD_ID, "vitrina"),
                BlockEntityType.Builder.of(
                        VitrinaBlockEntity::new,
                        ToolkinBlocks.VITRINA
                ).build(null)
        );
    }
}