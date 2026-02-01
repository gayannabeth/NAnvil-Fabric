package gay.mountainspring.nanvil.datagen;

import java.util.concurrent.CompletableFuture;

import gay.mountainspring.nanvil.NAnvil;
import gay.mountainspring.nanvil.block.NAnvilBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.registry.RegistryWrapper.WrapperLookup;

public class NAnvilLangGen extends FabricLanguageProvider {
	public NAnvilLangGen(FabricDataOutput dataOutput, CompletableFuture<WrapperLookup> registryLookup) {
		super(dataOutput, registryLookup);
	}
	
	@Override
	public void generateTranslations(WrapperLookup registryLookup, TranslationBuilder builder) {
		builder.add(NAnvilBlocks.NETHERITE_ANVIL, "Netherite Anvil");
		
		builder.add(NAnvil.MOD_ID + ".config", "Netherite Anvil Options");
		builder.add(NAnvil.MOD_ID + ".config.netherite_anvil.no_repair_cost_chance", "No Repair Cost Chance");
		builder.add(NAnvil.MOD_ID + ".config.netherite_anvil.extra_damage", "Netherite Anvil Extra Damage");
		builder.add(NAnvil.MOD_ID + ".config.netherite_anvil.no_repair_cost_chance.tooltip", "Chance for the Netherite Anvil to not increase the repair cost value of an item");
		builder.add(NAnvil.MOD_ID + ".config.netherite_anvil.extra_damage.tooltip", "Extra damage from a falling Netherite Anvil");
	}
}