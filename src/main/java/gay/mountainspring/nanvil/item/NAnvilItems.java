package gay.mountainspring.nanvil.item;

import gay.mountainspring.nanvil.NAnvil;
import gay.mountainspring.nanvil.block.NAnvilBlocks;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class NAnvilItems {
	private NAnvilItems() {}
	
	public static void init() {}
	
	public static final Item NETHERITE_ANVIL = Registry.register(Registries.ITEM, Identifier.of(NAnvil.MOD_ID, "netherite_anvil"), new BlockItem(NAnvilBlocks.NETHERITE_ANVIL, new Item.Settings().fireproof()));
}