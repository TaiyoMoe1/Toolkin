package dev.toolkin.block;

import dev.toolkin.Toolkin;
import dev.toolkin.vinculo.VinculoBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

/**
 * Registro de bloques e items del mod Toolkin
 */
public class ToolkinBlocks {

    // =========================
    // BLOQUES
    // =========================

    public static final Block VITRINA = new Block(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .strength(3.0f)
    );

    public static final Block VINCULO = new VinculoBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .strength(4.0f)
    );

    // =========================
    // REGISTRO
    // =========================

    public static void register() {

        // ---- Bloques ----
        Registry.register(
                BuiltInRegistries.BLOCK,
                ResourceLocation.fromNamespaceAndPath(Toolkin.MOD_ID, "vitrina"),
                VITRINA
        );

        Registry.register(
                BuiltInRegistries.BLOCK,
                ResourceLocation.fromNamespaceAndPath(Toolkin.MOD_ID, "vinculo"),
                VINCULO
        );

        // ---- Items de bloques (CLAVE) ----
        Registry.register(
                BuiltInRegistries.ITEM,
                ResourceLocation.fromNamespaceAndPath(Toolkin.MOD_ID, "vitrina"),
                new BlockItem(VITRINA, new Item.Properties())
        );

        Registry.register(
                BuiltInRegistries.ITEM,
                ResourceLocation.fromNamespaceAndPath(Toolkin.MOD_ID, "vinculo"),
                new BlockItem(VINCULO, new Item.Properties())
        );
    }
}
