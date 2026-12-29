package net.xgjs.iron_fence.datagen;

import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.WeatheringCopper;
import net.xgjs.iron_fence.IronFenceMod;
import net.xgjs.iron_fence.IronFenceModBlocks;
import org.jspecify.annotations.NonNull;

public class IronFenceModelProvider extends ModelProvider {
    public IronFenceModelProvider(PackOutput output) {
        super(output, IronFenceMod.MOD_ID);
    }

    @Override
    protected void registerModels(@NonNull BlockModelGenerators blockModelGenerators, @NonNull ItemModelGenerators itemModelGenerators) {
        blockModelGenerators.familyWithExistingFullBlock(Blocks.IRON_BLOCK)
                .fence(IronFenceModBlocks.IRON_FENCE.get()).fenceGate(IronFenceModBlocks.IRON_FENCE_GATE.get());
        blockModelGenerators.familyWithExistingFullBlock(Blocks.NETHERITE_BLOCK)
                .fence(IronFenceModBlocks.NETHERITE_FENCE.get()).fenceGate(IronFenceModBlocks.NETHERITE_FENCE_GATE.get());
        blockModelGenerators.familyWithExistingFullBlock(Blocks.DIAMOND_BLOCK)
                .fence(IronFenceModBlocks.DIAMOND_FENCE.get()).fenceGate(IronFenceModBlocks.DIAMOND_FENCE_GATE.get());
        blockModelGenerators.familyWithExistingFullBlock(Blocks.GOLD_BLOCK)
                .fence(IronFenceModBlocks.GOLD_FENCE.get()).fenceGate(IronFenceModBlocks.GOLD_FENCE_GATE.get());
        blockModelGenerators.familyWithExistingFullBlock(Blocks.EMERALD_BLOCK)
                .fence(IronFenceModBlocks.EMERALD_FENCE.get()).fenceGate(IronFenceModBlocks.EMERALD_FENCE_GATE.get());
        WeatheringCopper.WeatherState.forEach(state -> {
            blockModelGenerators.familyWithExistingFullBlock(Blocks.COPPER_BLOCK.weathering().pick(state))
                    .fence(IronFenceModBlocks.COPPER_FENCES.weathering().pick(state).get())
                    .fenceGate(IronFenceModBlocks.COPPER_FENCE_GATES.weathering().pick(state).get());
            blockModelGenerators.familyWithExistingFullBlock(Blocks.COPPER_BLOCK.weathering().pick(state))
                    .fence(IronFenceModBlocks.COPPER_FENCES.waxed().pick(state).get())
                    .fenceGate(IronFenceModBlocks.COPPER_FENCE_GATES.waxed().pick(state).get());
        });
    }

    @Override
    public @NonNull String getName() {
        return "IronFenceModelProvider";
    }
}
