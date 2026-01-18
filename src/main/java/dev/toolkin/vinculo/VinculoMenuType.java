package dev.toolkin.vinculo;

import dev.toolkin.Toolkin;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;

/**
 * Registro del MenuType del Vínculo
 * Fabric / Minecraft 1.21.1
 */
public final class VinculoMenuType {

    public static MenuType<VinculoMenu> VINCULO_MENU;

    private VinculoMenuType() {}

    public static void register() {
        VINCULO_MENU = Registry.register(
                BuiltInRegistries.MENU,
                ResourceLocation.fromNamespaceAndPath(Toolkin.MOD_ID, "vinculo"),
                new MenuType<>(
                        VinculoMenu::new,
                        FeatureFlags.DEFAULT_FLAGS
                )
        );
    }
}
