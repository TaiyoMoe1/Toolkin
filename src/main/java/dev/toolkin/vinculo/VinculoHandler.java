package dev.toolkin.vinculo;

import dev.toolkin.vinculo.dto.VinculoItemData;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.component.CustomData;

public final class VinculoHandler {

    private VinculoHandler() {}

    public static void handle(Player player) {

        // 🔍 Revisar mano principal
        ItemStack main = player.getMainHandItem();
        VinculoItemData data = tryRead(main);

        // 🔍 Si no sirve, revisar mano secundaria
        if (data == null) {
            ItemStack off = player.getOffhandItem();
            data = tryRead(off);
        }

        if (data == null) {
            player.sendSystemMessage(Component.literal(
                    "[Vínculo] Ningún objeto con vínculo en las manos."
            ));
            return;
        }

        // ✅ Confirmación correcta
        player.sendSystemMessage(Component.literal(
                "[Vínculo] Tipo: " + data.kind()
        ));
    }

    private static VinculoItemData tryRead(ItemStack stack) {
        if (stack == null || stack.isEmpty()) return null;

        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        if (data == null) return null;

        return VinculoDataReader.read(stack);
    }
}
