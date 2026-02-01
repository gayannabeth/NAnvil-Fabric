package gay.mountainspring.nanvil.datagen;

import java.util.concurrent.CompletableFuture;

import gay.mountainspring.aquifer.datagen.AquiferBlockLootTableProvider;
import gay.mountainspring.nanvil.block.NAnvilBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.registry.RegistryWrapper.WrapperLookup;

public class NAnvilBlockLootGen extends AquiferBlockLootTableProvider {
	public NAnvilBlockLootGen(FabricDataOutput dataOutput, CompletableFuture<WrapperLookup> registryLookup) {
		super(dataOutput, registryLookup);
	}
	
	@Override
	public void generate() {
		this.addDrop(NAnvilBlocks.NETHERITE_ANVIL);
	}
}