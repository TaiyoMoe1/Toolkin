package dev.toolkin.client;

import dev.toolkin.vinculo.VinculoMenuType;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.screenhandler.v1.ScreenRegistry;

public class ToolkinClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {

        ScreenRegistry.register(
                VinculoMenuType.VINCULO_MENU,
                VinculoScreen::new
        );

        System.out.println("[Toolkin] VinculoScreen registrada correctamente");
    }
}
