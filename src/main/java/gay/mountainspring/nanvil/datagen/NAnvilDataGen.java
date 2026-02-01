package gay.mountainspring.nanvil.datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator.Pack;

public class NAnvilDataGen implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator gen) {
		Pack pack = gen.createPack();
		
		pack.addProvider(NAnvilBlockLootGen::new);
		pack.addProvider(NAnvilBlockStatesModelGen::new);
		pack.addProvider(NAnvilLangGen::new);
		pack.addProvider(NAnvilRecipeGen::new);
		NAnvilTagGen.BlockTagGen blockTagGen = pack.addProvider(NAnvilTagGen.BlockTagGen::new);
		pack.addProvider((output, lookup) -> new NAnvilTagGen.ItemTagGen(output, lookup, blockTagGen));
	}
}