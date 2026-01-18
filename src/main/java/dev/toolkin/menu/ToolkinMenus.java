package dev.toolkin.menu;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;

public final class ToolkinMenus {

    public static MenuType<VitrinaMenu> VITRINA;

    public static void register() {
        VITRINA = net.minecraft.core.Registry.register(
                BuiltInRegistries.MENU,
                ResourceLocation.fromNamespaceAndPath("toolkin", "vitrina"),
                new MenuType<>(VitrinaMenu::new, FeatureFlags.DEFAULT_FLAGS)
        );
    }

    private ToolkinMenus() {}
}
