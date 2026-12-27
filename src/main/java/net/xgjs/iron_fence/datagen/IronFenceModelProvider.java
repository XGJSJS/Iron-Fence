package net.xgjs.iron_fence.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.WeatheringCopper;
import net.xgjs.iron_fence.init.IronFenceModBlocks;
import org.jspecify.annotations.NonNull;

public class IronFenceModelProvider extends FabricModelProvider {
    public IronFenceModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(@NonNull BlockModelGenerators blockModelGenerators) {
        familyWithoutFullCube(blockModelGenerators, Blocks.IRON_BLOCK)
                .fence(IronFenceModBlocks.IRON_FENCE).fenceGate(IronFenceModBlocks.IRON_FENCE_GATE);
        familyWithoutFullCube(blockModelGenerators, Blocks.NETHERITE_BLOCK)
                .fence(IronFenceModBlocks.NETHERITE_FENCE).fenceGate(IronFenceModBlocks.NETHERITE_FENCE_GATE);
        familyWithoutFullCube(blockModelGenerators, Blocks.DIAMOND_BLOCK)
                .fence(IronFenceModBlocks.DIAMOND_FENCE).fenceGate(IronFenceModBlocks.DIAMOND_FENCE_GATE);
        familyWithoutFullCube(blockModelGenerators, Blocks.GOLD_BLOCK)
                .fence(IronFenceModBlocks.GOLD_FENCE).fenceGate(IronFenceModBlocks.GOLD_FENCE_GATE);
        familyWithoutFullCube(blockModelGenerators, Blocks.EMERALD_BLOCK)
                .fence(IronFenceModBlocks.EMERALD_FENCE).fenceGate(IronFenceModBlocks.EMERALD_FENCE_GATE);
        WeatheringCopper.WeatherState.forEach(state -> {
            familyWithoutFullCube(blockModelGenerators, Blocks.COPPER_BLOCK.weathering().pick(state))
                    .fence(IronFenceModBlocks.COPPER_FENCES.weathering().pick(state))
                    .fenceGate(IronFenceModBlocks.COPPER_FENCE_GATES.weathering().pick(state));
            familyWithoutFullCube(blockModelGenerators, Blocks.COPPER_BLOCK.weathering().pick(state))
                    .fence(IronFenceModBlocks.COPPER_FENCES.waxed().pick(state))
                    .fenceGate(IronFenceModBlocks.COPPER_FENCE_GATES.waxed().pick(state));
        });
    }

    @Override
    public void generateItemModels(@NonNull ItemModelGenerators itemModelGenerators) {}

    @Override
    public @NonNull String getName() {
        return "IronFenceModelProvider";
    }

    public static BlockModelGenerators.BlockFamilyProvider familyWithoutFullCube(BlockModelGenerators blockModelGenerators, final Block block) {
        TexturedModel model = BlockModelGenerators.TEXTURED_MODELS.getOrDefault(block, TexturedModel.CUBE.get(block));
        return blockModelGenerators.new BlockFamilyProvider(model.getMapping());
    }
}
