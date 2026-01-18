package dev.toolkin;

import dev.toolkin.block.ToolkinBlocks;
import dev.toolkin.event.ToolkinCombatEvents;
import dev.toolkin.event.ToolkinEvents;
import dev.toolkin.vinculo.VinculoMenuType;
import net.fabricmc.api.ModInitializer;

public class Toolkin implements ModInitializer {

	public static final String MOD_ID = "toolkin";

	@Override
	public void onInitialize() {

		// Bloques
		ToolkinBlocks.register();

		// Eventos
		ToolkinEvents.register();
		ToolkinCombatEvents.register();

		// Menus
		VinculoMenuType.register();

		System.out.println("[Toolkin] Inicializado correctamente");
	}
}

