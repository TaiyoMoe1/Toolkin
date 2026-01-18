package dev.toolkin.util;

import dev.toolkin.data.ToolkinData;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;

/**
 * Utilidades para pausar/reanudar el progreso de Toolkin.
 */
public final class ToolkinPauseUtil {

    public static void pause(ItemStack stack) {
        CompoundTag root = ToolkinNbt.getRoot(stack);
        root.putBoolean(ToolkinData.PAUSED, true);
    }

    public static void resume(ItemStack stack) {
        CompoundTag root = ToolkinNbt.getRoot(stack);
        root.remove(ToolkinData.PAUSED);
    }

    public static boolean isPaused(ItemStack stack) {
        CompoundTag root = ToolkinNbt.getRoot(stack);
        return root.getBoolean(ToolkinData.PAUSED);
    }

    private ToolkinPauseUtil() {}
}
