package gay.mountainspring.nanvil.client;

import gay.mountainspring.nanvil.client.gui.screen.ingame.NetheriteAnvilScreen;
import gay.mountainspring.nanvil.config.NAnvilConfig;
import gay.mountainspring.nanvil.screen.NAnvilScreenHandlerTypes;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.minecraft.client.gui.screen.ingame.HandledScreens;

public class NAnvilClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		HandledScreens.register(NAnvilScreenHandlerTypes.NETHERITE_ANVIL, NetheriteAnvilScreen::new);
		
		ClientLifecycleEvents.CLIENT_STOPPING.register(client -> {
			NAnvilConfig.save();
		});
	}
}