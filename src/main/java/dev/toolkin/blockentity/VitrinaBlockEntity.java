package dev.toolkin.blockentity;

import dev.toolkin.menu.VitrinaMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

/**
 * BlockEntity de la Vitrina
 * - Inventario real de 1 slot
 * - Persistente (NBT)
 * - Proveedor de menú (MenuProvider)
 */
public class VitrinaBlockEntity extends BlockEntity
        implements Container, MenuProvider {

    // Inventario real (1 slot)
    private NonNullList<ItemStack> items =
            NonNullList.withSize(1, ItemStack.EMPTY);

    public VitrinaBlockEntity(BlockPos pos, BlockState state) {
        super(ToolkinBlockEntities.VITRINA, pos, state);
    }

    // =========================
    // Container
    // =========================

    @Override
    public int getContainerSize() {
        return 1;
    }

    @Override
    public boolean isEmpty() {
        return items.get(0).isEmpty();
    }

    @Override
    public ItemStack getItem(int slot) {
        return items.get(0);
    }

    @Override
    public ItemStack removeItem(int slot, int amount) {
        ItemStack stack = ContainerHelper.removeItem(items, slot, amount);
        if (!stack.isEmpty()) {
            setChanged();
        }
        return stack;
    }

    @Override
    public ItemStack removeItemNoUpdate(int slot) {
        return ContainerHelper.takeItem(items, slot);
    }

    @Override
    public void setItem(int slot, ItemStack stack) {
        items.set(0, stack);
        setChanged();
    }

    @Override
    public boolean stillValid(Player player) {
        return true;
    }

    @Override
    public void clearContent() {
        items.set(0, ItemStack.EMPTY);
    }

    // =========================
    // NBT (persistencia)
    // =========================

    @Override
    protected void saveAdditional(
            CompoundTag tag,
            HolderLookup.Provider provider
    ) {
        super.saveAdditional(tag, provider);
        ContainerHelper.saveAllItems(tag, items, provider);
    }

    @Override
    protected void loadAdditional(
            CompoundTag tag,
            HolderLookup.Provider provider
    ) {
        super.loadAdditional(tag, provider);
        items = NonNullList.withSize(1, ItemStack.EMPTY);
        ContainerHelper.loadAllItems(tag, items, provider);
    }

    // =========================
    // MenuProvider (CLAVE)
    // =========================

    @Override
    public Component getDisplayName() {
        return Component.literal("Vitrina");
    }

    @Override
    public AbstractContainerMenu createMenu(
            int syncId,
            Inventory playerInventory,
            Player player
    ) {
        // 🔥 CONECTA EL MENÚ AL INVENTARIO REAL
        return new VitrinaMenu(syncId, playerInventory, this);
    }
}