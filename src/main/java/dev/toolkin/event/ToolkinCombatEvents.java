package dev.toolkin.event;

import dev.toolkin.util.ToolkinStatsUtil;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

/**
 * Toolkin – Combate
 *
 * ✔ Cuenta SOLO mobs asesinados
 * ✔ NO cuenta golpes
 * ✔ NO calcula bonus
 * ✔ NO calcula progreso
 * ✔ Solo acumula estadísticas crudas
 */
public final class ToolkinCombatEvents {

    public static void register() {

        ServerLivingEntityEvents.AFTER_DEATH.register(
                (LivingEntity entity, DamageSource source) -> {

                    if (!(source.getEntity() instanceof Player player)) {
                        return;
                    }

                    ItemStack weapon = player.getMainHandItem();
                    if (weapon.isEmpty()) return;

                    ResourceLocation mobId =
                            BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType());

                    if (mobId == null) return;

                    // 🔹 Modificar el item
                    ToolkinStatsUtil.addMob(weapon, mobId.toString());

                    // 🔹 REASIGNAR el item a la mano (CLAVE EN 1.21)
                    player.setItemInHand(player.getUsedItemHand(), weapon);
                }
        );
    }

    private ToolkinCombatEvents() {}
}

