package dev.toolkin.vinculo;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

/**
 * Bloque Vínculo
 * (Fabric / MC 1.21.1)
 */
public class VinculoBlock extends Block {

    public VinculoBlock(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useWithoutItem(
            BlockState state,
            Level level,
            BlockPos pos,
            Player player,
            BlockHitResult hit
    ) {

        if (!level.isClientSide && player instanceof ServerPlayer sp) {

            System.out.println("[Toolkin] VinculoBlock.useWithoutItem ejecutado");

            sp.openMenu(new SimpleMenuProvider(
                    (syncId, inv, p) -> new VinculoMenu(syncId, inv),
                    Component.literal("Vínculo")
            ));
        }

        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}
