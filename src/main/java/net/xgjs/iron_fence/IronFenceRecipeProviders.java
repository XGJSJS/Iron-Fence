package net.xgjs.iron_fence;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.xgjs.iron_fence.init.IronFenceModBlocks;
import net.xgjs.iron_fence.init.IronFenceModItems;

import java.util.concurrent.CompletableFuture;

public class IronFenceRecipeProviders extends FabricRecipeProvider {
    public IronFenceRecipeProviders(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    private static final TagKey<Item> FENCE_GATES = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "fence_gates"));

    @Override
    public void buildRecipes(RecipeOutput exporter) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, IronFenceModItems.DIAMOND_FENCE_GATE)
                .requires(FENCE_GATES)
                .requires(Items.DIAMOND)
                .unlockedBy(getHasName(Items.DIAMOND), has(Items.DIAMOND))
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, IronFenceModItems.EMERALD_FENCE_GATE)
                .requires(FENCE_GATES)
                .requires(Items.EMERALD)
                .unlockedBy(getHasName(Items.EMERALD), has(Items.EMERALD))
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, IronFenceModBlocks.COPPER_FENCE_GATES.unaffected())
                .requires(FENCE_GATES)
                .requires(Items.COPPER_INGOT)
                .unlockedBy(getHasName(Items.COPPER_INGOT), has(Items.COPPER_INGOT))
                .save(exporter);

        netheriteSmithing(exporter, IronFenceModItems.DIAMOND_FENCE_GATE, RecipeCategory.BUILDING_BLOCKS, IronFenceModItems.NETHERITE_FENCE_GATE);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, IronFenceModBlocks.COPPER_FENCES.unaffected(), 6)
                .pattern("121")
                .pattern("121")
                .define('1', Items.COPPER_BLOCK)
                .define('2', Items.COPPER_INGOT)
                .unlockedBy(getHasName(Items.COPPER_INGOT), has(Items.COPPER_INGOT))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, IronFenceModItems.DIAMOND_FENCE, 6)
                .pattern("121")
                .pattern("121")
                .define('1', Items.DIAMOND_BLOCK)
                .define('2', Items.DIAMOND)
                .unlockedBy(getHasName(Items.DIAMOND), has(Items.DIAMOND))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, IronFenceModItems.EMERALD_FENCE, 6)
                .pattern("121")
                .pattern("121")
                .define('1', Items.EMERALD_BLOCK)
                .define('2', Items.EMERALD)
                .unlockedBy(getHasName(Items.EMERALD), has(Items.EMERALD))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, IronFenceModItems.GOLD_FENCE, 3)
                .pattern("121")
                .pattern("121")
                .define('1', Items.GOLD_INGOT)
                .define('2', Items.GOLD_NUGGET)
                .unlockedBy(getHasName(Items.GOLD_INGOT), has(Items.GOLD_INGOT))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, IronFenceModItems.GOLD_FENCE_GATE)
                .pattern("121")
                .pattern("121")
                .define('1', Items.GOLD_NUGGET)
                .define('2', Items.GOLD_INGOT)
                .unlockedBy(getHasName(Items.GOLD_INGOT), has(Items.GOLD_INGOT))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, IronFenceModItems.IRON_FENCE, 3)
                .pattern("121")
                .pattern("121")
                .define('1', Items.IRON_INGOT)
                .define('2', Items.IRON_NUGGET)
                .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, IronFenceModItems.IRON_FENCE_GATE)
                .pattern("121")
                .pattern("121")
                .define('1', Items.IRON_NUGGET)
                .define('2', Items.IRON_INGOT)
                .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, IronFenceModItems.NETHERITE_FENCE, 6)
                .pattern("121")
                .pattern("121")
                .define('1', Items.NETHERITE_BLOCK)
                .define('2', Items.NETHERITE_INGOT)
                .unlockedBy(getHasName(Items.NETHERITE_INGOT), has(Items.NETHERITE_INGOT))
                .save(exporter);
    }
}
