package gay.mountainspring.nanvil.screen;

import gay.mountainspring.nanvil.NAnvil;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.util.Identifier;

public class NAnvilScreenHandlerTypes {
	public NAnvilScreenHandlerTypes() {}
	
	public static void init() {}
	
	public static final ScreenHandlerType<NetheriteAnvilScreenHandler> NETHERITE_ANVIL = Registry.register(Registries.SCREEN_HANDLER, Identifier.of(NAnvil.MOD_ID, "netherite_anvil"), new ScreenHandlerType<>(NetheriteAnvilScreenHandler::new, FeatureFlags.VANILLA_FEATURES));
}