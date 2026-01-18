package dev.toolkin.util;

import dev.toolkin.data.ToolkinKeys;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;

/**
 * Utilidades centralizadas para acceder a datos persistentes del ItemStack
 * usando Data Components (Minecraft 1.21+).
 */
public final class ToolkinNbt {

    /**
     * Obtiene (o crea) el CompoundTag raíz del mod Toolkin dentro del ItemStack.
     */
    public static CompoundTag getRoot(ItemStack stack) {
        CustomData customData = stack.get(DataComponents.CUSTOM_DATA);

        CompoundTag tag = (customData != null)
                ? customData.copyTag()
                : new CompoundTag();

        if (!tag.contains(ToolkinKeys.ROOT)) {
            tag.put(ToolkinKeys.ROOT, new CompoundTag());
        }

        stack.set(DataComponents.CUSTOM_DATA, CustomData.of(tag));
        return tag.getCompound(ToolkinKeys.ROOT);
    }

    /**
     * Verifica si el ItemStack ya tiene datos de Toolkin.
     */
    public static boolean hasData(ItemStack stack) {
        CustomData customData = stack.get(DataComponents.CUSTOM_DATA);
        if (customData == null) {
            return false;
        }

        CompoundTag tag = customData.copyTag();
        return tag.contains(ToolkinKeys.ROOT);
    }

    private ToolkinNbt() {}
}
