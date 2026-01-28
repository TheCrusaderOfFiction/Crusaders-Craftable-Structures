package net.wolfygames7237.CrusadersCraftableStructures;

import com.mojang.logging.LogUtils;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimplePreparableReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraftforge.event.AddReloadListenerEvent;
import net.minecraftforge.network.NetworkEvent;
import net.wolfygames7237.CrusadersCraftableStructures.Item.ModCreativeModeTabs;
import net.wolfygames7237.CrusadersCraftableStructures.Item.ModItem;
import net.wolfygames7237.CrusadersCraftableStructures.blocks.ModBlocks;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.wolfygames7237.CrusadersCraftableStructures.blocks.entity.ModBlockEntities;
import net.wolfygames7237.CrusadersCraftableStructures.recipe.ModRecipeTypes;
import net.wolfygames7237.CrusadersCraftableStructures.recipe.ModRecipes;
import net.wolfygames7237.CrusadersCraftableStructures.screen.BlockCompressorScreen;
import net.wolfygames7237.CrusadersCraftableStructures.screen.ModMenuTypes;
import net.wolfygames7237.CrusadersCraftableStructures.screen.StructureBuilderScreen;
import org.slf4j.Logger;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Supplier;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(CrusadersCraftableStructures.MOD_ID)
public class CrusadersCraftableStructures
{
    public static final String MOD_ID = "crusaderscraftablestructures";
    private static final Logger LOGGER = LogUtils.getLogger();
       private static int messageID = 0;

    private static final Set<ResourceLocation> BLOCKED_RECIPES = Set.of(
    );

    public CrusadersCraftableStructures(FMLJavaModLoadingContext context)
    {
        IEventBus modEventBus = context.getModEventBus();

        ModCreativeModeTabs.register(modEventBus);
        ModItem.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModBlockEntities.register(modEventBus);
        ModMenuTypes.register(modEventBus);
        ModRecipes.register(modEventBus);
        ModRecipeTypes.register(modEventBus);

        modEventBus.addListener(this::commonSetup);

        MinecraftForge.EVENT_BUS.register(this);

        modEventBus.addListener(this::addCreative);

        context.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }
    private void commonSetup(final FMLCommonSetupEvent event)
    {
        event.enqueueWork(() -> {
        });
    }
    public static <T> void addNetworkMessage(Class<T> messageType, BiConsumer<T, FriendlyByteBuf> encoder, Function<FriendlyByteBuf, T> decoder, BiConsumer<T, Supplier<NetworkEvent.Context>> messageConsumer) {
        ++messageID;
    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event) {
    if(event.getTabKey() == CreativeModeTabs.INGREDIENTS) {

    }
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event)
    {

    }

    @SubscribeEvent
    public void onAddReloadListener(AddReloadListenerEvent event) {
        event.addListener(new SimplePreparableReloadListener<Void>() {
            @Override
            protected Void prepare(ResourceManager resourceManager, ProfilerFiller profiler) {
                return null;
            }

            @Override
            protected void apply(Void unused, ResourceManager resourceManager, ProfilerFiller profiler) {
                RecipeManager recipeManager = event.getServerResources().getRecipeManager();

                try {
                    // Access the private "recipes" field: Map<RecipeType<?>, Map<ResourceLocation, Recipe<?>>>
                    Field recipesField = RecipeManager.class.getDeclaredField("recipes");
                    recipesField.setAccessible(true);

                    Map<RecipeType<?>, Map<ResourceLocation, Recipe<?>>> recipes =
                            (Map<RecipeType<?>, Map<ResourceLocation, Recipe<?>>>) recipesField.get(recipeManager);

                    // Create a new filtered copy
                    Map<RecipeType<?>, Map<ResourceLocation, Recipe<?>>> filtered = new HashMap<>();
                    int removedCount = 0;

                    for (Map.Entry<RecipeType<?>, Map<ResourceLocation, Recipe<?>>> typeEntry : recipes.entrySet()) {
                        Map<ResourceLocation, Recipe<?>> innerMap = new HashMap<>(typeEntry.getValue());
                        for (ResourceLocation blocked : BLOCKED_RECIPES) {
                            if (innerMap.remove(blocked) != null) {
                                removedCount++;
                                LOGGER.info("Removed recipe: {}", blocked);
                            }
                        }
                        filtered.put(typeEntry.getKey(), innerMap);
                    }

                    LOGGER.info("Total recipes removed: {}", removedCount);

                    // Replace the original map
                    recipesField.set(recipeManager, filtered);

                } catch (Exception e) {
                    LOGGER.error("Failed to modify RecipeManager recipes", e);
                }
            }
        });
    }

    // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents
    {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event)
        {
            event.enqueueWork(() -> {

                MenuScreens.register(ModMenuTypes.STRUCTURE_BUILDER_MENU.get(), StructureBuilderScreen::new);
                MenuScreens.register(ModMenuTypes.BLOCK_COMPRESSOR_MENU.get(), BlockCompressorScreen::new);
                });
        }
    }

}
