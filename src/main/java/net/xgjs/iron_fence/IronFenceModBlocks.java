package net.xgjs.iron_fence;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.*;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.xgjs.iron_fence.block.WeatheringCopperFenceBlock;
import net.xgjs.iron_fence.block.WeatheringCopperFenceGateBlock;
import net.xgjs.iron_fence.block.WeatheringDeferredCopperBlocks;

import java.util.function.Supplier;

public class IronFenceModBlocks {
	public static final WoodType METAL = new WoodType("metal", BlockSetType.IRON, SoundType.METAL, SoundType.METAL, SoundEvents.FENCE_GATE_CLOSE, SoundEvents.FENCE_GATE_OPEN);
	public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(IronFenceMod.MOD_ID);
	public static final DeferredBlock<Block> IRON_FENCE = registerFence("iron", Blocks.IRON_BLOCK);
	public static final DeferredBlock<Block> IRON_FENCE_GATE = registerFenceGate("iron", Blocks.IRON_BLOCK);
	public static final DeferredBlock<Block> NETHERITE_FENCE = registerFence("netherite", Blocks.NETHERITE_BLOCK);
	public static final DeferredBlock<Block> NETHERITE_FENCE_GATE = registerFenceGate("netherite", Blocks.NETHERITE_BLOCK);
	public static final DeferredBlock<Block> DIAMOND_FENCE = registerFence("diamond", Blocks.DIAMOND_BLOCK);
	public static final DeferredBlock<Block> DIAMOND_FENCE_GATE = registerFenceGate("diamond", Blocks.DIAMOND_BLOCK);
	public static final DeferredBlock<Block> GOLD_FENCE = registerFence("gold", Blocks.GOLD_BLOCK);
	public static final DeferredBlock<Block> GOLD_FENCE_GATE = registerFenceGate("gold", Blocks.GOLD_BLOCK);
	public static final DeferredBlock<Block> EMERALD_FENCE = registerFence("emerald", Blocks.EMERALD_BLOCK);
	public static final DeferredBlock<Block> EMERALD_FENCE_GATE = registerFenceGate("emerald", Blocks.EMERALD_BLOCK);
	public static final WeatheringDeferredCopperBlocks COPPER_FENCES = WeatheringDeferredCopperBlocks.create("copper_fence",
			IronFenceModBlocks.REGISTRY, FenceBlock::new, WeatheringCopperFenceBlock::new,
			state -> BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_BLOCK));
	public static final WeatheringDeferredCopperBlocks COPPER_FENCE_GATES = WeatheringDeferredCopperBlocks.create("copper_fence_gate",
			IronFenceModBlocks.REGISTRY, p -> new FenceGateBlock(METAL, p), WeatheringCopperFenceGateBlock::new,
			state -> BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_BLOCK));

	private static DeferredBlock<Block> register(String id, Supplier<Block> blockSupplier) {
		return REGISTRY.register(id, blockSupplier);
	}

	private static DeferredBlock<Block> registerFence(String id, Block copy) {
		return register(id + "_fence", () -> new FenceBlock(BlockBehaviour.Properties.ofFullCopy(copy)));
	}

	public static DeferredBlock<Block> registerFenceGate(String id, Block copy) {
		return register(id + "_fence_gate", () -> new FenceGateBlock(METAL, BlockBehaviour.Properties.ofFullCopy(copy)));
	}
}
