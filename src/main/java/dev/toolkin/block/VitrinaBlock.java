package dev.toolkin.block;

import com.mojang.serialization.MapCodec;
import dev.toolkin.blockentity.VitrinaBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public class VitrinaBlock extends BaseEntityBlock {

    // 🔹 Requerido en 1.21
    public static final MapCodec<VitrinaBlock> CODEC = simpleCodec(VitrinaBlock::new);

    public VitrinaBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    // =========================
    // BlockEntity
    // =========================

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new VitrinaBlockEntity(pos, state);
    }

    // =========================
    // CLICK CON ÍTEM
    // =========================
    @Override
    protected ItemInteractionResult useItemOn(
            ItemStack stack,
            BlockState state,
            Level level,
            BlockPos pos,
            Player player,
            net.minecraft.world.InteractionHand hand,
            BlockHitResult hit
    ) {

        if (level.isClientSide()) {
            return ItemInteractionResult.SUCCESS;
        }

        // Por ahora dejamos que Minecraft maneje el click con ítem
        return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    // =========================
    // CLICK CON MANO VACÍA
    // =========================
    @Override
    protected InteractionResult useWithoutItem(
            BlockState state,
            Level level,
            BlockPos pos,
            Player player,
            BlockHitResult hit
    ) {

        if (level.isClientSide()) {
            return InteractionResult.SUCCESS;
        }

        if (!(player instanceof ServerPlayer serverPlayer)) {
            return InteractionResult.PASS;
        }

        BlockEntity blockEntity = level.getBlockEntity(pos);
        if (!(blockEntity instanceof VitrinaBlockEntity vitrina)) {
            return InteractionResult.PASS;
        }

        // ✅ FORMA CORRECTA EN MC 1.21
        serverPlayer.openMenu(vitrina);

        return InteractionResult.CONSUME;
    }
}
