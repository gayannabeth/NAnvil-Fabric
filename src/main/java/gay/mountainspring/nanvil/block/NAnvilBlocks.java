package gay.mountainspring.nanvil.block;

import gay.mountainspring.nanvil.NAnvil;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.MapColor;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class NAnvilBlocks {
	private NAnvilBlocks() {}
	
	public static void init() {}
	
	public static final Block NETHERITE_ANVIL = Registry.register(Registries.BLOCK, Identifier.of(NAnvil.MOD_ID, "netherite_anvil"), new NetheriteAnvilBlock(AbstractBlock.Settings.create().mapColor(MapColor.BLACK).requiresTool().strength(50.0f, 1200.0f).sounds(NAnvilBlockSoundGroups.NETHERITE_ANVIL).pistonBehavior(PistonBehavior.BLOCK)));
}