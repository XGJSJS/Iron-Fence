package net.xgjs.iron_fence;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class IronFenceModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(IronFenceMod.MOD_ID);
	public static final DeferredItem<BlockItem> IRON_FENCE;
	public static final DeferredItem<BlockItem> IRON_FENCE_GATE;
	public static final DeferredItem<BlockItem> NETHERITE_FENCE;
	public static final DeferredItem<BlockItem> NETHERITE_FENCE_GATE;
	public static final DeferredItem<BlockItem> DIAMOND_FENCE;
	public static final DeferredItem<BlockItem> DIAMOND_FENCE_GATE;
	public static final DeferredItem<BlockItem> GOLD_FENCE;
	public static final DeferredItem<BlockItem> GOLD_FENCE_GATE;
	public static final DeferredItem<BlockItem> EMERALD_FENCE;
	public static final DeferredItem<BlockItem> EMERALD_FENCE_GATE;

	private static DeferredItem<BlockItem> block(DeferredBlock<Block> block) {
		return REGISTRY.register(block.getId().getPath(), () -> new BlockItem(block.get(), new Item.Properties()));
	}

	static  {
		IRON_FENCE = block(IronFenceModBlocks.IRON_FENCE);
		IRON_FENCE_GATE = block(IronFenceModBlocks.IRON_FENCE_GATE);
		NETHERITE_FENCE = block(IronFenceModBlocks.NETHERITE_FENCE);
		NETHERITE_FENCE_GATE = block(IronFenceModBlocks.NETHERITE_FENCE_GATE);
		DIAMOND_FENCE = block(IronFenceModBlocks.DIAMOND_FENCE);
		DIAMOND_FENCE_GATE = block(IronFenceModBlocks.DIAMOND_FENCE_GATE);
		GOLD_FENCE = block(IronFenceModBlocks.GOLD_FENCE);
		GOLD_FENCE_GATE = block(IronFenceModBlocks.GOLD_FENCE_GATE);
		EMERALD_FENCE = block(IronFenceModBlocks.EMERALD_FENCE);
		EMERALD_FENCE_GATE = block(IronFenceModBlocks.EMERALD_FENCE_GATE);
		IronFenceModBlocks.COPPER_FENCES.forEach(IronFenceModItems::block);
		IronFenceModBlocks.COPPER_FENCE_GATES.forEach(IronFenceModItems::block);
	}
}
