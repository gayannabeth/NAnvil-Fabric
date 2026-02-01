package gay.mountainspring.nanvil.datagen;

import java.util.concurrent.CompletableFuture;

import org.jetbrains.annotations.Nullable;

import gay.mountainspring.nanvil.block.NAnvilBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider.BlockTagProvider;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider.ItemTagProvider;
import net.minecraft.registry.RegistryWrapper.WrapperLookup;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.ItemTags;

public class NAnvilTagGen {
	private NAnvilTagGen() {}
	
	protected static final class BlockTagGen extends BlockTagProvider {
		public BlockTagGen(FabricDataOutput output, CompletableFuture<WrapperLookup> registriesFuture) {
			super(output, registriesFuture);
		}
		
		@Override
		protected void configure(WrapperLookup wrapperLookup) {
			this.getOrCreateTagBuilder(BlockTags.ANVIL).add(NAnvilBlocks.NETHERITE_ANVIL);
		}
	}
	
	protected static final class ItemTagGen extends ItemTagProvider {
		public ItemTagGen(FabricDataOutput output, CompletableFuture<WrapperLookup> completableFuture, @Nullable NAnvilTagGen.BlockTagGen blockTagProvider) {
			super(output, completableFuture, blockTagProvider);
		}
		
		@Override
		protected void configure(WrapperLookup wrapperLookup) {
			this.copy(BlockTags.ANVIL, ItemTags.ANVIL);
		}
	}
}