package gay.mountainspring.nanvil;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import gay.mountainspring.aquifer.Aquifer;
import gay.mountainspring.nanvil.block.NAnvilBlocks;
import gay.mountainspring.nanvil.config.NAnvilConfig;
import gay.mountainspring.nanvil.item.NAnvilItems;
import gay.mountainspring.nanvil.screen.NAnvilScreenHandlerTypes;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.Items;

public class NAnvil implements ModInitializer {
	public static final String MOD_ID = "nanvil";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
	public static final Gson GSON = new GsonBuilder()
			.registerTypeHierarchyAdapter(NAnvilConfig.class, NAnvilConfig.getSerializer())
			.create();
	
	@Override
	public void onInitialize() {
		NAnvilScreenHandlerTypes.init();
		NAnvilBlocks.init();
		NAnvilItems.init();
		
		ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(Aquifer.NANVIL_ID, entries -> {
			entries.addAfter(Items.DAMAGED_ANVIL, NAnvilItems.NETHERITE_ANVIL);
		});
		
		NAnvilConfig.init();
	}
}