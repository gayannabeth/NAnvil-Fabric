package gay.mountainspring.nanvil.datagen;

import gay.mountainspring.aquifer.datagen.AquiferBlockStates;
import gay.mountainspring.nanvil.block.NAnvilBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;

public class NAnvilBlockStatesModelGen extends FabricModelProvider {
	public NAnvilBlockStatesModelGen(FabricDataOutput output) {
		super(output);
	}
	
	@Override
	public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
		AquiferBlockStates.registerAnvil(blockStateModelGenerator, NAnvilBlocks.NETHERITE_ANVIL);
	}
	
	@Override
	public void generateItemModels(ItemModelGenerator itemModelGenerator) {}
}