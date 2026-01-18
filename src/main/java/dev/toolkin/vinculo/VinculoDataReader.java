package dev.toolkin.vinculo;

import dev.toolkin.vinculo.dto.*;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Convierte NBT Toolkin a DTOs de lectura para el Vínculo
 */
public final class VinculoDataReader {

    private VinculoDataReader() {}

    public static VinculoItemData read(ItemStack stack) {

        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        if (data == null) {
            return new VinculoItemData(
                    VinculoItemData.ItemKind.UNKNOWN,
                    0L,
                    null,
                    null
            );
        }

        CompoundTag root = data.copyTag();
        if (!root.contains("toolkin")) {
            return new VinculoItemData(
                    VinculoItemData.ItemKind.UNKNOWN,
                    0L,
                    null,
                    null
            );
        }

        CompoundTag toolkin = root.getCompound("toolkin");
        long lastUsed = toolkin.getLong("last_used");
        CompoundTag stats = toolkin.getCompound("stats");

        // =========================
        // ARMAS – MOBS APRENDIDOS
        // =========================
        WeaponStats weaponStats = null;

        if (stats.contains("mobs")) {
            CompoundTag mobs = stats.getCompound("mobs");
            List<WeaponMobStat> list = new ArrayList<>();

            for (String key : mobs.getAllKeys()) {
                int kills = mobs.getInt(key);
                list.add(new WeaponMobStat(key, kills, 0.0));
            }

            list.sort(Comparator.comparingInt(WeaponMobStat::kills).reversed());
            if (list.size() > 3) {
                list = list.subList(0, 3);
            }

            weaponStats = new WeaponStats(list);
        }

        // =========================
        // HERRAMIENTAS
        // =========================
        ToolStats toolStats = null;

        if (stats.contains("blocks") || stats.contains("biomes")) {

            List<ToolBlockStat> blocks = new ArrayList<>();
            if (stats.contains("blocks")) {
                CompoundTag blockTag = stats.getCompound("blocks");
                for (String key : blockTag.getAllKeys()) {
                    blocks.add(
                            new ToolBlockStat(
                                    key,
                                    blockTag.getInt(key),
                                    0.0
                            )
                    );
                }
            }

            List<ToolBiomeStat> biomes = new ArrayList<>();
            if (stats.contains("biomes")) {
                CompoundTag biomeTag = stats.getCompound("biomes");
                for (String key : biomeTag.getAllKeys()) {
                    biomes.add(
                            new ToolBiomeStat(
                                    key,
                                    biomeTag.getDouble(key)
                            )
                    );
                }
            }

            double height = toolkin.contains("height")
                    ? toolkin.getDouble("height")
                    : 0.0;

            toolStats = new ToolStats(height, biomes, blocks);
        }

        // =========================
        // CLASIFICACIÓN DEL ITEM
        // =========================
        VinculoItemData.ItemKind kind =
                weaponStats != null ? VinculoItemData.ItemKind.WEAPON :
                        toolStats != null   ? VinculoItemData.ItemKind.TOOL :
                                VinculoItemData.ItemKind.UNKNOWN;

        return new VinculoItemData(
                kind,
                lastUsed,
                weaponStats,
                toolStats
        );
    }
}
