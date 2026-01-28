package net.wolfygames7237.CrusadersCraftableStructures.Item;

import net.wolfygames7237.CrusadersCraftableStructures.CrusadersCraftableStructures;
import net.wolfygames7237.CrusadersCraftableStructures.blocks.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, CrusadersCraftableStructures.MOD_ID);

    public static final RegistryObject<CreativeModeTab> Craftable_Structures = CREATIVE_MODE_TABS.register("craftable_structures",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.STRUCTURE_BUILDER.get()))
                    .title(Component.translatable("creativetab.craftable_structures"))
                    .displayItems((itemDisplayParameters, output) -> {

                        output.accept(ModItem.COBBLESTONE_PLACER.get());
                        output.accept(ModItem.MAGMA_BLOCK_PLACER.get());
                        output.accept(ModItem.BED_PLACER.get());
                        output.accept(ModItem.DIRT_PLACER.get());
                        output.accept(ModItem.STONE_PLACER.get());
                        output.accept(ModItem.OAK_LEAVES_PLACER.get());
                        output.accept(ModItem.MOB_FARM_STRUCTURE.get());
                        output.accept(ModItem.IRON_FARM_STRUCTURE.get());
                        output.accept(ModItem.SUGARCANE_FARM_STRUCTURE.get());
                        output.accept(ModItem.MAGMA_FARM_STRUCTURE.get());
                        output.accept(ModBlocks.STRUCTURE_BUILDER.get());
                        output.accept(ModBlocks.BLOCK_COMPRESSOR.get());
                    })
                    .build());


    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
