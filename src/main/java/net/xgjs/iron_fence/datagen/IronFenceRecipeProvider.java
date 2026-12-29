package net.xgjs.iron_fence.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.*;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.xgjs.iron_fence.init.IronFenceModBlocks;
import net.xgjs.iron_fence.init.IronFenceModItems;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public class IronFenceRecipeProvider extends FabricRecipeProvider {
    private static final TagKey<Item> FENCE_GATES = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "fence_gates"));

    public IronFenceRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected @NonNull RecipeProvider createRecipeProvider(HolderLookup.@NonNull Provider registries, @NonNull BootstrapContext<Recipe<?>> recipes, @NonNull BootstrapContext<Advancement> advancements) {
        return new RecipeProvider(recipes, advancements) {
            @Override
            public void buildRecipes() {
                shapeless(RecipeCategory.BUILDING_BLOCKS, IronFenceModItems.DIAMOND_FENCE_GATE)
                        .requires(FENCE_GATES)
                        .requires(Items.DIAMOND)
                        .unlockedBy(getHasName(Items.DIAMOND), has(Items.DIAMOND))
                        .save(this.output);

                shapeless(RecipeCategory.BUILDING_BLOCKS, IronFenceModItems.EMERALD_FENCE_GATE)
                        .requires(FENCE_GATES)
                        .requires(Items.EMERALD)
                        .unlockedBy(getHasName(Items.EMERALD), has(Items.EMERALD))
                        .save(this.output);

                shapeless(RecipeCategory.BUILDING_BLOCKS, IronFenceModBlocks.COPPER_FENCE_GATES.weathering().unaffected())
                        .requires(FENCE_GATES)
                        .requires(Items.COPPER_INGOT)
                        .unlockedBy(getHasName(Items.COPPER_INGOT), has(Items.COPPER_INGOT))
                        .save(this.output);

                netheriteSmithing(IronFenceModItems.DIAMOND_FENCE_GATE, RecipeCategory.BUILDING_BLOCKS, IronFenceModItems.NETHERITE_FENCE_GATE);

                shaped(RecipeCategory.BUILDING_BLOCKS, IronFenceModBlocks.COPPER_FENCES.weathering().unaffected(), 6)
                        .pattern("121")
                        .pattern("121")
                        .define('1', Items.COPPER_BLOCK.weathering().unaffected())
                        .define('2', Items.COPPER_INGOT)
                        .unlockedBy(getHasName(Items.COPPER_INGOT), has(Items.COPPER_INGOT))
                        .save(this.output);

                shaped(RecipeCategory.BUILDING_BLOCKS, IronFenceModItems.DIAMOND_FENCE, 6)
                        .pattern("121")
                        .pattern("121")
                        .define('1', Items.DIAMOND_BLOCK)
                        .define('2', Items.DIAMOND)
                        .unlockedBy(getHasName(Items.DIAMOND), has(Items.DIAMOND))
                        .save(this.output);

                shaped(RecipeCategory.BUILDING_BLOCKS, IronFenceModItems.EMERALD_FENCE, 6)
                        .pattern("121")
                        .pattern("121")
                        .define('1', Items.EMERALD_BLOCK)
                        .define('2', Items.EMERALD)
                        .unlockedBy(getHasName(Items.EMERALD), has(Items.EMERALD))
                        .save(this.output);

                shaped(RecipeCategory.BUILDING_BLOCKS, IronFenceModItems.GOLD_FENCE, 3)
                        .pattern("121")
                        .pattern("121")
                        .define('1', Items.GOLD_INGOT)
                        .define('2', Items.GOLD_NUGGET)
                        .unlockedBy(getHasName(Items.GOLD_INGOT), has(Items.GOLD_INGOT))
                        .save(this.output);

                shaped(RecipeCategory.BUILDING_BLOCKS, IronFenceModItems.GOLD_FENCE_GATE)
                        .pattern("121")
                        .pattern("121")
                        .define('1', Items.GOLD_NUGGET)
                        .define('2', Items.GOLD_INGOT)
                        .unlockedBy(getHasName(Items.GOLD_INGOT), has(Items.GOLD_INGOT))
                        .save(this.output);

                shaped(RecipeCategory.BUILDING_BLOCKS, IronFenceModItems.IRON_FENCE, 3)
                        .pattern("121")
                        .pattern("121")
                        .define('1', Items.IRON_INGOT)
                        .define('2', Items.IRON_NUGGET)
                        .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
                        .save(this.output);

                shaped(RecipeCategory.BUILDING_BLOCKS, IronFenceModItems.IRON_FENCE_GATE)
                        .pattern("121")
                        .pattern("121")
                        .define('1', Items.IRON_NUGGET)
                        .define('2', Items.IRON_INGOT)
                        .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
                        .save(this.output);

                shaped(RecipeCategory.BUILDING_BLOCKS, IronFenceModItems.NETHERITE_FENCE, 6)
                        .pattern("121")
                        .pattern("121")
                        .define('1', Items.NETHERITE_BLOCK)
                        .define('2', Items.NETHERITE_INGOT)
                        .unlockedBy(getHasName(Items.NETHERITE_INGOT), has(Items.NETHERITE_INGOT))
                        .save(this.output);
            }
        };
    }

    @Override
    public @NonNull String getName() {
        return "IronFenceRecipeProvider";
    }
}
