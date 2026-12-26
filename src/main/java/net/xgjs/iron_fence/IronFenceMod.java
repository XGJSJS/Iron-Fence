package net.xgjs.iron_fence;

import com.mojang.logging.LogUtils;
import net.minecraft.data.DataProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import org.slf4j.Logger;

import java.util.List;
import java.util.Set;

@Mod(IronFenceMod.MOD_ID)
public class IronFenceMod {
	public static final String MOD_ID = "iron_fence";
	public static final Logger LOGGER = LogUtils.getLogger();

	public IronFenceMod(IEventBus modEventBus) {
		IronFenceModBlocks.REGISTRY.register(modEventBus);
		IronFenceModItems.REGISTRY.register(modEventBus);

		modEventBus.addListener(this::addCreativeContents);
		modEventBus.addListener(this::onGatherData);
		LOGGER.info("Iron Fence Mod loaded");
	}

	private void addCreativeContents(BuildCreativeModeTabContentsEvent event) {
		if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
			event.accept(IronFenceModItems.IRON_FENCE);
			event.accept(IronFenceModItems.IRON_FENCE_GATE);
			event.accept(IronFenceModItems.NETHERITE_FENCE);
			event.accept(IronFenceModItems.NETHERITE_FENCE_GATE);
			event.accept(IronFenceModBlocks.DIAMOND_FENCE);
			event.accept(IronFenceModBlocks.DIAMOND_FENCE_GATE);
			event.accept(IronFenceModBlocks.GOLD_FENCE);
			event.accept(IronFenceModBlocks.GOLD_FENCE_GATE);
			event.accept(IronFenceModBlocks.EMERALD_FENCE);
			event.accept(IronFenceModBlocks.EMERALD_FENCE_GATE);
			IronFenceModBlocks.COPPER_FENCES.forEach(event::accept);
			IronFenceModBlocks.COPPER_FENCE_GATES.forEach(event::accept);
		}
	}

	@SubscribeEvent
	public void onGatherData(final GatherDataEvent event) {
		event.getGenerator().addProvider(event.includeServer(), new IronFenceRecipeProvider(event.getGenerator().getPackOutput(), event.getLookupProvider()));
		event.getGenerator().addProvider(
				event.includeServer(),
                (DataProvider.Factory<LootTableProvider>) output -> new LootTableProvider(
                        output,
                        Set.of(),
                        List.of(new LootTableProvider.SubProviderEntry(
                                IronFenceLootTableSubProviders::new,
                                LootContextParamSets.BLOCK
						)), event.getLookupProvider()));
	}
}
