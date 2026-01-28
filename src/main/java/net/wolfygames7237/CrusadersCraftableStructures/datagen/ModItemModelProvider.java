package net.wolfygames7237.CrusadersCraftableStructures.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.wolfygames7237.CrusadersCraftableStructures.CrusadersCraftableStructures;
import net.wolfygames7237.CrusadersCraftableStructures.Item.ModItem;
import net.wolfygames7237.CrusadersCraftableStructures.blocks.ModBlocks;


import java.lang.reflect.Field;

public class ModItemModelProvider extends ItemModelProvider {

    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, CrusadersCraftableStructures.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        complexBlock(ModBlocks.STRUCTURE_BUILDER.get());
        complexBlock(ModBlocks.BLOCK_COMPRESSOR.get());

        blockItem(ModItem.MOB_FARM_STRUCTURE, Blocks.COBBLESTONE_WALL);
        blockItem(ModItem.IRON_FARM_STRUCTURE, Blocks.IRON_BLOCK);
        itemItem(ModItem.SUGARCANE_FARM_STRUCTURE, Items.SUGAR_CANE);
        itemItem(ModItem.MAGMA_FARM_STRUCTURE, Items.MAGMA_CREAM);
        blockItem(ModItem.BED_PLACER, Blocks.WHITE_WOOL);


        generatePlacerModels();
    }
    private void generatePlacerModels() {
        // Loop through all your ModItems
        ModItem.ITEMS.getEntries().stream()
                .filter(regObj -> regObj.getId().getPath().endsWith("_placer"))
                .forEach(regObj -> {
                    Item placer = regObj.get();

                    // Extract the prefix (remove "_PLACER")
                    String prefix = regObj.getId().getPath().replace("_placer", "");

                    // Attempt to find a corresponding block in ModBlocks or vanilla Blocks
                    Block block = getBlockForPrefix(prefix);

                    if (block == Blocks.AIR) {
                        System.out.println("[ItemModelProvider] Warning: Could not find block for placer " + regObj.getId());
                        return;
                    }

                    // Generate the item model
                    blockItem(regObj, block);
                    System.out.println("[ItemModelProvider] Generated placer model: " + regObj.getId() + " -> " + block);
                });
    }

    /** Lookup block by prefix in ModBlocks first, then vanilla Blocks */
    private Block getBlockForPrefix(String prefix) {
        // Try ModBlocks first
        try {
            for (Field field : ModBlocks.class.getDeclaredFields()) {
                if (field.getName().equalsIgnoreCase(prefix) && RegistryObject.class.isAssignableFrom(field.getType())) {
                    RegistryObject<Block> ro = (RegistryObject<Block>) field.get(null);
                    return ro.get();
                }
            }
        } catch (IllegalAccessException ignored) {}

        // Fallback to vanilla Blocks
        try {
            for (Field field : Blocks.class.getDeclaredFields()) {
                if (field.getName().equalsIgnoreCase(prefix) && Block.class.isAssignableFrom(field.getType())) {
                    return (Block) field.get(null);
                }
            }
        } catch (IllegalAccessException ignored) {}

        return Blocks.AIR;
    }

    private ItemModelBuilder complexBlock(Block block) {
        return withExistingParent(ForgeRegistries.BLOCKS.getKey(block).getPath(), new ResourceLocation(CrusadersCraftableStructures.MOD_ID,
                "block/" + ForgeRegistries.BLOCKS.getKey(block).getPath()));
    }

    private ItemModelBuilder blockItem(RegistryObject<Item> itemReg, Block block) {
        ResourceLocation blockId = ForgeRegistries.BLOCKS.getKey(block);
        String path = blockId.getPath();
        String namespace = blockId.getNamespace();

        // Fence items
        if (block instanceof FenceBlock) {
            return withExistingParent(
                    itemReg.getId().getPath(),
                    new ResourceLocation("minecraft", "block/fence_inventory")
            ).texture(
                    "texture",
                    new ResourceLocation(namespace, "block/" + path.replace("_fence", ""))
            );
        }

        // Wall items - keep 3D shape, point to base block texture
        if (block instanceof WallBlock) {
            String baseTexture = path.replace("_wall", "");
            return withExistingParent(
                    itemReg.getId().getPath(),
                    new ResourceLocation("minecraft", "block/wall_inventory")
            ).texture(
                    "wall",
                    new ResourceLocation("minecraft", "block/" + baseTexture)
            );
        }

        // Default block item
        return withExistingParent(
                itemReg.getId().getPath(),
                new ResourceLocation("minecraft", "block/" + path)
        );
    }
    private ItemModelBuilder itemItem(RegistryObject<Item> itemReg, Item textureItem) {
        ResourceLocation textureId = ForgeRegistries.ITEMS.getKey(textureItem);

        return withExistingParent(
                itemReg.getId().getPath(),
                new ResourceLocation("minecraft", "item/generated")
        ).texture(
                "layer0",
                new ResourceLocation(textureId.getNamespace(), "item/" + textureId.getPath())
        );
    }


}
