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
import org.apache.commons.lang3.function.TriFunction;

import java.util.function.BiFunction;
import java.util.function.Function;

public class IronFenceModBlocks {
	public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(IronFenceMod.MOD_ID);
	public static final WoodType METAL;
	public static final DeferredBlock<Block> IRON_FENCE;
	public static final DeferredBlock<Block> IRON_FENCE_GATE;
	public static final DeferredBlock<Block> NETHERITE_FENCE;
	public static final DeferredBlock<Block> NETHERITE_FENCE_GATE;
	public static final DeferredBlock<Block> DIAMOND_FENCE;
	public static final DeferredBlock<Block> DIAMOND_FENCE_GATE;
	public static final DeferredBlock<Block> GOLD_FENCE;
	public static final DeferredBlock<Block> GOLD_FENCE_GATE;
	public static final DeferredBlock<Block> EMERALD_FENCE;
	public static final DeferredBlock<Block> EMERALD_FENCE_GATE;
	public static final WeatheringCopperCollection<DeferredBlock<Block>> COPPER_FENCES;
	public static final WeatheringCopperCollection<DeferredBlock<Block>> COPPER_FENCE_GATES;

	public static DeferredBlock<Block> register(String id, Function<BlockBehaviour.Properties, Block> factory, BlockBehaviour.Properties settings) {
        return BLOCKS.registerBlock(id, factory, () -> settings);
	}

	public static DeferredBlock<Block> registerFence(String id, Block copy) {
		return register(id + "_fence", FenceBlock::new, BlockBehaviour.Properties.ofFullCopy(copy));
	}

	public static DeferredBlock<Block> registerFenceGate(String id, Block copy) {
		return register(id + "_fence_gate", settings -> new FenceGateBlock(METAL, settings), BlockBehaviour.Properties.ofFullCopy(copy));
	}

	public static <WaxedBlock extends Block, WeatheringBlock extends Block & WeatheringCopper> WeatheringCopperCollection<DeferredBlock<Block>> registerDeferred(WeatheringCopperCollection<String> ids, TriFunction<String, Function<BlockBehaviour.Properties, Block>, BlockBehaviour.Properties, DeferredBlock<Block>> register, BiFunction<WeatheringCopper.WeatherState, BlockBehaviour.Properties, WaxedBlock> waxedBlockFactory, BiFunction<WeatheringCopper.WeatherState, BlockBehaviour.Properties, WeatheringBlock> weatheringFactory, Function<WeatheringCopper.WeatherState, BlockBehaviour.Properties> propertiesSupplier) {
		return ids.apply(
				weatheringId -> WeatheringCopperCollection.zipMap(
						WeatheringCopperCollection.STATES, weatheringId,
						(state, id) -> register.apply(id, p -> weatheringFactory.apply(state, p), propertiesSupplier.apply(state))
				),
				waxedId -> WeatheringCopperCollection.zipMap(
						WeatheringCopperCollection.STATES, waxedId,
						(state, id) -> register.apply(id, p -> waxedBlockFactory.apply(state, p), propertiesSupplier.apply(state))
				)
		);
	}

	public static <WaxedBlock extends Block, WeatheringBlock extends Block & WeatheringCopper> WeatheringCopperCollection<DeferredBlock<Block>> registerDeferred(String basename, TriFunction<String, Function<BlockBehaviour.Properties, Block>, BlockBehaviour.Properties, DeferredBlock<Block>> register, BiFunction<WeatheringCopper.WeatherState, BlockBehaviour.Properties, WaxedBlock> waxedBlockFactory, BiFunction<WeatheringCopper.WeatherState, BlockBehaviour.Properties, WeatheringBlock> weatheringFactory, Function<WeatheringCopper.WeatherState, BlockBehaviour.Properties> propertiesSupplier) {
		return registerDeferred(WeatheringCopperCollection.prefixWithState(WeatheringCopperCollection.create(basename)), register, waxedBlockFactory, weatheringFactory, propertiesSupplier);
	}

	static {
		METAL = WoodType.register(new WoodType("metal", BlockSetType.IRON, SoundType.METAL, SoundType.METAL, SoundEvents.FENCE_GATE_CLOSE, SoundEvents.FENCE_GATE_OPEN));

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
		COPPER_FENCES = registerDeferred("copper_fence", IronFenceModBlocks::register,
				(_, p) -> new FenceBlock(p), WeatheringCopperFenceBlock::new,
				state -> BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_BLOCK.weathering().pick(state)));
		COPPER_FENCE_GATES = registerDeferred("copper_fence_gate", IronFenceModBlocks::register,
				(_, p) -> new FenceGateBlock(METAL, p), WeatheringCopperFenceGateBlock::new,
				state -> BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_BLOCK.weathering().pick(state)));
	}
}