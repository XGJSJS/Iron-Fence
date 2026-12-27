package net.xgjs.iron_fence.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;
import net.xgjs.iron_fence.init.IronFenceModBlocks;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public class IronFenceLootTableProvider extends FabricBlockLootSubProvider {
    protected IronFenceLootTableProvider(FabricPackOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        dropSelf(IronFenceModBlocks.IRON_FENCE);
        dropSelf(IronFenceModBlocks.IRON_FENCE_GATE);
        dropSelf(IronFenceModBlocks.NETHERITE_FENCE);
        dropSelf(IronFenceModBlocks.NETHERITE_FENCE_GATE);
        dropSelf(IronFenceModBlocks.DIAMOND_FENCE);
        dropSelf(IronFenceModBlocks.DIAMOND_FENCE_GATE);
        dropSelf(IronFenceModBlocks.GOLD_FENCE);
        dropSelf(IronFenceModBlocks.GOLD_FENCE_GATE);
        dropSelf(IronFenceModBlocks.EMERALD_FENCE);
        dropSelf(IronFenceModBlocks.EMERALD_FENCE_GATE);
        IronFenceModBlocks.COPPER_FENCES.forEach(this::dropSelf);
        IronFenceModBlocks.COPPER_FENCE_GATES.forEach(this::dropSelf);
    }

    @Override
    public @NonNull String getName() {
        return "IronFenceLootTableProvider";
    }
}
