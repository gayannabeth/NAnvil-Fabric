package gay.mountainspring.nanvil.client.modmenu;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;

import gay.mountainspring.nanvil.config.NAnvilConfig;

public class NAnvilModMenu implements ModMenuApi {
	@Override
	public ConfigScreenFactory<?> getModConfigScreenFactory() {
		return parent -> NAnvilConfig.getConfigBuilder().setParentScreen(parent).build();
	}
}