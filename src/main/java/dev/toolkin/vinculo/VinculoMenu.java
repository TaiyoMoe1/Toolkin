package dev.toolkin.vinculo;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;

/**
 * Vínculo – Menu (SERVER SIDE)
 * Solo lectura de datos Toolkin
 */
public class VinculoMenu extends AbstractContainerMenu {

    public VinculoMenu(int syncId, Inventory inventory) {
        super((MenuType<?>) null, syncId);
    }

    @Override
    public boolean stillValid(Player player) {
        return true; // siempre válido (no hay slots)
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        return ItemStack.EMPTY; // no shift-click
    }
}
