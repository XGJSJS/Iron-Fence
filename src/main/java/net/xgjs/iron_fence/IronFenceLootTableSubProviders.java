package net.xgjs.iron_fence;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.NotNull;

import java.util.Set;

public class IronFenceLootTableSubProviders extends BlockLootSubProvider {
    protected IronFenceLootTableSubProviders(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.DEFAULT_FLAGS, registries);
    }

    @Override
    protected @NotNull Iterable<Block> getKnownBlocks() {
        return IronFenceModBlocks.REGISTRY.getEntries().stream()
                .map(e -> (Block) e.value())
                .toList();
    }

    @Override
    public void generate() {
        dropSelf(IronFenceModBlocks.IRON_FENCE.get());
        dropSelf(IronFenceModBlocks.IRON_FENCE_GATE.get());
        dropSelf(IronFenceModBlocks.NETHERITE_FENCE.get());
        dropSelf(IronFenceModBlocks.NETHERITE_FENCE_GATE.get());
        dropSelf(IronFenceModBlocks.DIAMOND_FENCE.get());
        dropSelf(IronFenceModBlocks.DIAMOND_FENCE_GATE.get());
        dropSelf(IronFenceModBlocks.GOLD_FENCE.get());
        dropSelf(IronFenceModBlocks.GOLD_FENCE_GATE.get());
        dropSelf(IronFenceModBlocks.EMERALD_FENCE.get());
        dropSelf(IronFenceModBlocks.EMERALD_FENCE_GATE.get());
        IronFenceModBlocks.COPPER_FENCES.forEach(block -> dropSelf(block.get()));
        IronFenceModBlocks.COPPER_FENCE_GATES.forEach(block -> dropSelf(block.get()));
    }
}
