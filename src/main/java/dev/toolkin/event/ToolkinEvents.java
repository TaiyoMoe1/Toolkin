package dev.toolkin.event;

import dev.toolkin.data.ToolkinData;
import dev.toolkin.util.ToolkinDecayUtil;
import dev.toolkin.util.ToolkinNbt;
import dev.toolkin.util.ToolkinStatsUtil;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public final class ToolkinEvents {

    public static void register() {

        PlayerBlockBreakEvents.AFTER.register(
                (Level world,
                 Player player,
                 BlockPos pos,
                 BlockState state,
                 BlockEntity blockEntity) -> {

                    // ===== Solo servidor =====
                    if (world.isClientSide()) return;
                    if (!(player instanceof ServerPlayer)) return;

                    ItemStack tool = player.getMainHandItem();
                    if (tool.isEmpty()) return;

                    // =========================
                    // NBT Toolkin
                    // =========================
                    CompoundTag root = ToolkinNbt.getRoot(tool);

                    // =========================
                    // DECAIMIENTO (al reactivar)
                    // =========================
                    if (root.contains(ToolkinData.BLOCKS)) {
                        ToolkinDecayUtil.applyDecay(
                                root.getCompound(ToolkinData.BLOCKS),
                                root,
                                world
                        );
                    }

                    if (root.contains(ToolkinData.BIOMES)) {
                        ToolkinDecayUtil.applyDecay(
                                root.getCompound(ToolkinData.BIOMES),
                                root,
                                world
                        );
                    }

                    // =========================
                    // REGISTRO DE USO
                    // =========================
                    root.putLong(ToolkinData.LAST_USED, world.getGameTime());

                    // =========================
                    // BIOMAS
                    // =========================
                    CompoundTag biomes = root.contains(ToolkinData.BIOMES)
                            ? root.getCompound(ToolkinData.BIOMES)
                            : new CompoundTag();

                    ResourceKey<Biome> biomeKey = world.getBiome(pos).unwrapKey().orElse(null);
                    if (biomeKey != null) {
                        String biomeId = biomeKey.location().toString();

                        double current = biomes.getDouble(biomeId);
                        double updated = increaseProgress(current);

                        biomes.putDouble(biomeId, updated);
                        root.put(ToolkinData.BIOMES, biomes);
                    }

                    // =========================
                    // ALTURA DOMINANTE
                    // =========================
                    double currentHeight = root.contains(ToolkinData.HEIGHT)
                            ? root.getDouble(ToolkinData.HEIGHT)
                            : pos.getY();

                    double learnedHeight = learnHeight(currentHeight, pos.getY());
                    root.putDouble(ToolkinData.HEIGHT, learnedHeight);

                    // =========================
                    // BLOQUES
                    // =========================
                    CompoundTag blocks = root.contains(ToolkinData.BLOCKS)
                            ? root.getCompound(ToolkinData.BLOCKS)
                            : new CompoundTag();

                    ResourceLocation blockId = state.getBlock()
                            .builtInRegistryHolder()
                            .key()
                            .location();

                    double blockCurrent = blocks.getDouble(blockId.toString());
                    double blockUpdated = increaseProgress(blockCurrent);

                    blocks.putDouble(blockId.toString(), blockUpdated);
                    root.put(ToolkinData.BLOCKS, blocks);

                    // =========================
                    // ESTADÍSTICA CRUDA (si quieres)
                    // =========================
                    ToolkinStatsUtil.addBlock(tool, blockId.toString());
                }
        );
    }

    /**
     * Curva de aprendizaje no lineal
     */
    private static double increaseProgress(double current) {
        if (current >= 100.0) return 100.0;

        double delta = Math.max(0.15, (100.0 - current) * 0.025);
        return Math.min(100.0, current + delta);
    }

    /**
     * Ajuste suave de altura dominante
     */
    private static double learnHeight(double current, int newY) {
        double factor = 0.1;
        return current + (newY - current) * factor;
    }

    private ToolkinEvents() {}
}
