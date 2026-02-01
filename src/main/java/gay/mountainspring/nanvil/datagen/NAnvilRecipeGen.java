package gay.mountainspring.nanvil.datagen;

import java.util.concurrent.CompletableFuture;

import gay.mountainspring.nanvil.item.NAnvilItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.RecipeExporter;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.item.Items;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryWrapper.WrapperLookup;

public class NAnvilRecipeGen extends FabricRecipeProvider {
	public NAnvilRecipeGen(FabricDataOutput output, CompletableFuture<WrapperLookup> registriesFuture) {
		super(output, registriesFuture);
	}
	
	@Override
	public void generate(RecipeExporter exporter) {
		ShapedRecipeJsonBuilder.create(RecipeCategory.DECORATIONS, NAnvilItems.NETHERITE_ANVIL).pattern("BBB").pattern(" I ").pattern("III").input('B', Items.NETHERITE_BLOCK).input('I', Items.NETHERITE_INGOT).criterion("has_block", conditionsFromItem(Items.NETHERITE_BLOCK)).criterion("has_ingot", conditionsFromItem(Items.NETHERITE_INGOT)).offerTo(exporter);
	}
}