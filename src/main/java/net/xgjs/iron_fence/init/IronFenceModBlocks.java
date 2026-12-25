package net.xgjs.iron_fence.init;

import net.fabricmc.fabric.api.registry.OxidizableBlocksRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.xgjs.iron_fence.IronFenceMod;
import net.xgjs.iron_fence.block.WeatheringCopperBlocks;
import net.xgjs.iron_fence.block.WeatheringCopperFenceBlock;
import net.xgjs.iron_fence.block.WeatheringCopperFenceGateBlock;

import java.util.Objects;
import java.util.function.Function;

public class IronFenceModBlocks {
	public static final WoodType METAL = new WoodType("metal", BlockSetType.IRON, SoundType.METAL, SoundType.METAL, SoundEvents.FENCE_GATE_CLOSE, SoundEvents.FENCE_GATE_OPEN);
	public static final Block IRON_FENCE;
	public static final Block IRON_FENCE_GATE;
	public static final Block NETHERITE_FENCE;
	public static final Block NETHERITE_FENCE_GATE;
	public static final Block DIAMOND_FENCE;
	public static final Block DIAMOND_FENCE_GATE;
	public static final Block GOLD_FENCE;
	public static final Block GOLD_FENCE_GATE;
	public static final Block EMERALD_FENCE;
	public static final Block EMERALD_FENCE_GATE;
	public static final WeatheringCopperBlocks COPPER_FENCES;
	public static final WeatheringCopperBlocks COPPER_FENCE_GATES;

	public static void load() {}

	public static Block register(String id, Block block) {
		return Registry.register(BuiltInRegistries.BLOCK, ResourceLocation.fromNamespaceAndPath(IronFenceMod.MOD_ID, id), block);
	}

	public static Block registerFence(String id, Block copy) {
		return register(id + "_fence", new FenceBlock(BlockBehaviour.Properties.ofFullCopy(copy)));
	}

	public static Block registerFenceGate(String id, Block copy) {
		return register(id + "_fence_gate", new FenceGateBlock(METAL, BlockBehaviour.Properties.ofFullCopy(copy)));
	}

	public static Block register(final String id, final Function<BlockBehaviour.Properties, Block> factory, final BlockBehaviour.Properties properties) {
		return register(id, factory.apply(properties));
	}

	public static void registerOxidizableBlocks(WeatheringCopperBlocks blocks) {
		Objects.requireNonNull(blocks, "copperBlocks cannot be null!");
		blocks.weatheringMapping().forEach(OxidizableBlocksRegistry::registerOxidizableBlockPair);
		blocks.waxedMapping().forEach(OxidizableBlocksRegistry::registerWaxableBlockPair);
	}

	static {
		IRON_FENCE = registerFence("iron", Blocks.IRON_BLOCK);
		IRON_FENCE_GATE = registerFenceGate("iron", Blocks.IRON_BLOCK);
		NETHERITE_FENCE = registerFence("netherite", Blocks.NETHERITE_BLOCK);
		NETHERITE_FENCE_GATE = registerFenceGate("netherite", Blocks.NETHERITE_BLOCK);
		DIAMOND_FENCE = registerFence("diamond", Blocks.DIAMOND_BLOCK);
		DIAMOND_FENCE_GATE = registerFenceGate("diamond", Blocks.DIAMOND_BLOCK);
		GOLD_FENCE = registerFence("gold", Blocks.GOLD_BLOCK);
		GOLD_FENCE_GATE = registerFenceGate("gold", Blocks.GOLD_BLOCK);
		EMERALD_FENCE = registerFence("emerald", Blocks.EMERALD_BLOCK);
		EMERALD_FENCE_GATE = registerFenceGate("emerald", Blocks.EMERALD_BLOCK);
		COPPER_FENCES = WeatheringCopperBlocks.create("copper_fence",
				IronFenceModBlocks::register, FenceBlock::new, WeatheringCopperFenceBlock::new,
				state -> BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_BLOCK));
		COPPER_FENCE_GATES = WeatheringCopperBlocks.create("copper_fence_gate",
				IronFenceModBlocks::register, p -> new FenceGateBlock(METAL, p), WeatheringCopperFenceGateBlock::new,
				state -> BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_BLOCK));

		registerOxidizableBlocks(COPPER_FENCES);
		registerOxidizableBlocks(COPPER_FENCE_GATES);
	}
}