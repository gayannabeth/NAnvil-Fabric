package gay.mountainspring.nanvil.block;

import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.sound.SoundEvents;

public class NAnvilBlockSoundGroups {
	public static final BlockSoundGroup NETHERITE_ANVIL = new BlockSoundGroup(
			1.0f,
			1.0f,
			SoundEvents.BLOCK_NETHERITE_BLOCK_BREAK,
			SoundEvents.BLOCK_NETHERITE_BLOCK_STEP,
			SoundEvents.BLOCK_ANVIL_PLACE,
			SoundEvents.BLOCK_NETHERITE_BLOCK_HIT,
			SoundEvents.BLOCK_NETHERITE_BLOCK_FALL
		);
}