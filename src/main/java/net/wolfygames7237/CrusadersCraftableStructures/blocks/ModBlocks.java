package net.wolfygames7237.CrusadersCraftableStructures.blocks;

import net.wolfygames7237.CrusadersCraftableStructures.CrusadersCraftableStructures;
import net.wolfygames7237.CrusadersCraftableStructures.Item.ModItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.wolfygames7237.CrusadersCraftableStructures.blocks.custom.BlockCompressor;
import net.wolfygames7237.CrusadersCraftableStructures.blocks.custom.StructureBuilder;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, CrusadersCraftableStructures.MOD_ID);

    public static final RegistryObject<Block> STRUCTURE_BUILDER = registerBlock("structure_builder",
            () -> new StructureBuilder(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).noOcclusion()));

    public static final RegistryObject<Block> BLOCK_COMPRESSOR = registerBlock("block_compressor",
            () -> new BlockCompressor(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).noOcclusion()));


    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> RegistryObject<Item> registerBlockItem(String name, RegistryObject<T> block) {
        return ModItem.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}