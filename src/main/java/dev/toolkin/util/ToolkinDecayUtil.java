package dev.toolkin.util;

import dev.toolkin.data.ToolkinData;
import dev.toolkin.data.ToolkinDecay;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.Level;

/**
 * Lógica central del decaimiento de progreso.
 */
public final class ToolkinDecayUtil {

    public static void applyDecay(CompoundTag progressTag, CompoundTag root, Level world) {
        // ⛔ PAUSA ACTIVA → no decae
        if (root.getBoolean(ToolkinData.PAUSED)) return;

        if (!root.contains(ToolkinData.LAST_USED)) return;

        long lastUsed = root.getLong(ToolkinData.LAST_USED);
        long now = world.getGameTime();

        long elapsed = now - lastUsed;
        if (elapsed < ToolkinDecay.DECAY_INTERVAL_TICKS) return;

        long intervals = elapsed / ToolkinDecay.DECAY_INTERVAL_TICKS;
        double decayAmount = Math.min(
                intervals * ToolkinDecay.DECAY_STEP,
                ToolkinDecay.MAX_WEEKLY_DECAY
        );

        for (String key : progressTag.getAllKeys()) {
            double current = progressTag.getDouble(key);
            double decayed = Math.max(
                    ToolkinDecay.MIN_PROGRESS,
                    current - decayAmount
            );
            progressTag.putDouble(key, decayed);
        }

        root.putLong(ToolkinData.LAST_USED, now);
    }

    private ToolkinDecayUtil() {}
}
