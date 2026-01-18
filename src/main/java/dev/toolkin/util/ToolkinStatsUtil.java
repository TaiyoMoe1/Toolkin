package dev.toolkin.util;

import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;

/**
 * Estadísticas crudas de Toolkin
 * (conteo, NO progreso)
 */
public class ToolkinStatsUtil {

    // =========================
    // ROOT TOOLKIN
    // =========================
    private static CompoundTag getToolkinRoot(ItemStack stack) {
        CustomData data = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY);
        CompoundTag root = data.copyTag();

        if (!root.contains("toolkin")) {
            root.put("toolkin", new CompoundTag());
        }
        return root.getCompound("toolkin");
    }

    private static void save(ItemStack stack, CompoundTag toolkinRoot) {
        CompoundTag root = new CompoundTag();
        root.put("toolkin", toolkinRoot);

        stack.set(DataComponents.CUSTOM_DATA, CustomData.of(root));
    }

    // =========================
    // BLOQUES
    // =========================
    public static void addBlock(ItemStack stack, String blockId) {
        CompoundTag toolkin = getToolkinRoot(stack);

        CompoundTag stats = toolkin.contains("stats")
                ? toolkin.getCompound("stats")
                : new CompoundTag();

        CompoundTag blocks = stats.contains("blocks")
                ? stats.getCompound("blocks")
                : new CompoundTag();

        blocks.putInt(blockId, blocks.getInt(blockId) + 1);

        stats.put("blocks", blocks);
        toolkin.put("stats", stats);
        toolkin.putLong("last_used", System.currentTimeMillis());

        save(stack, toolkin);
    }

    // =========================
    // MOBS
    // =========================
    public static void addMob(ItemStack stack, String mobId) {
        CompoundTag toolkin = getToolkinRoot(stack);

        CompoundTag stats = toolkin.contains("stats")
                ? toolkin.getCompound("stats")
                : new CompoundTag();

        CompoundTag mobs = stats.contains("mobs")
                ? stats.getCompound("mobs")
                : new CompoundTag();

        mobs.putInt(mobId, mobs.getInt(mobId) + 1);

        stats.put("mobs", mobs);
        toolkin.put("stats", stats);
        toolkin.putLong("last_used", System.currentTimeMillis());

        save(stack, toolkin);
    }
}
