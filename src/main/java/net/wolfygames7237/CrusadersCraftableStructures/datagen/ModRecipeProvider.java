package net.wolfygames7237.CrusadersCraftableStructures.datagen;

import com.google.gson.JsonObject;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.common.crafting.conditions.IConditionBuilder;
import net.wolfygames7237.CrusadersCraftableStructures.Item.ModItem;
import net.wolfygames7237.CrusadersCraftableStructures.blocks.ModBlocks;
import net.wolfygames7237.CrusadersCraftableStructures.CrusadersCraftableStructures;
import net.wolfygames7237.CrusadersCraftableStructures.datagen.custom.BlockCompressorRecipeBuilder;
import net.wolfygames7237.CrusadersCraftableStructures.datagen.custom.StructureBuilderRecipeBuilder;


import java.util.List;
import java.util.function.Consumer;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {
    private static final List<ItemLike> COBBLESTONE_PLACER = List.of(ModItem.COBBLESTONE_PLACER.get());

    public ModRecipeProvider(PackOutput pOutput) {
        super(pOutput);
    }

    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> pWriter) {

        oreSmelting(pWriter, COBBLESTONE_PLACER, RecipeCategory.MISC, ModItem.STONE_PLACER.get(), 0f, 200, "cobblestone");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.BLOCK_COMPRESSOR.get())
                .pattern("SPS")
                .pattern("S S")
                .pattern("SSS")
                .define('S', Blocks.DEEPSLATE)
                .define('P', Blocks.PISTON)
                .unlockedBy(getHasName(Blocks.COBBLED_DEEPSLATE), has(Blocks.COBBLED_DEEPSLATE))
                .save(pWriter);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.STRUCTURE_BUILDER.get())
                .pattern("IR ")
                .pattern("I  ")
                .pattern("SSS")
                .define('S', Blocks.DEEPSLATE)
                .define('I', Items.IRON_INGOT)
                .define('R', Items.REDSTONE)
                .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
                .save(pWriter);




        new StructureBuilderRecipeBuilder(ModItem.MOB_FARM_STRUCTURE.get(), 1)
                .setIngredient(0, Ingredient.of(ModItem.COBBLESTONE_PLACER.get()),19)
                .setIngredient(1, Ingredient.of(ItemTags.TRAPDOORS), 64)
                .setIngredient(2, Ingredient.of(ItemTags.TRAPDOORS), 36)
                .setIngredient(3, Ingredient.of(Blocks.CHEST.asItem()), 2)
                .setIngredient(4, Ingredient.of(Blocks.HOPPER.asItem()), 5)
                .setIngredient(5, Ingredient.of(Items.WATER_BUCKET), 2)
                .unlockedBy("has_structure_builder", has(ModBlocks.STRUCTURE_BUILDER.get()))
                .save(pWriter, new ResourceLocation(CrusadersCraftableStructures.MOD_ID, "mob_farm"));
        new StructureBuilderRecipeBuilder(ModItem.SUGARCANE_FARM_STRUCTURE.get(), 1)
                .setIngredient(0, Ingredient.of(Blocks.COBBLESTONE),64)
                .setIngredient(1, Ingredient.of(Blocks.PISTON),18)
                .setIngredient(2, Ingredient.of(Blocks.OBSERVER), 18)
                .setIngredient(3, Ingredient.of(Items.REDSTONE), 39)
                .setIngredient(4, Ingredient.of(Blocks.CHEST.asItem()), 4)
                .setIngredient(5, Ingredient.of(Blocks.HOPPER.asItem()), 3)
                .setIngredient(6, Ingredient.of(Items.WATER_BUCKET), 2)
                .unlockedBy("has_structure_builder", has(ModBlocks.STRUCTURE_BUILDER.get()))
                .save(pWriter, new ResourceLocation(CrusadersCraftableStructures.MOD_ID, "sugarcane_farm"));
        new StructureBuilderRecipeBuilder(ModItem.IRON_FARM_STRUCTURE.get(), 1)
                .setIngredient(0, Ingredient.of(ModItem.STONE_PLACER.get()),16)
                .setIngredient(1, Ingredient.of(ModItem.DIRT_PLACER.get()), 3)
                .setIngredient(2, Ingredient.of(ModItem.BED_PLACER.get()), 3)
                .setIngredient(3, Ingredient.of(ItemTags.SIGNS), 9)
                .setIngredient(4, Ingredient.of(ItemTags.FENCE_GATES), 8)
                .setIngredient(5, Ingredient.of(Items.IRON_SHOVEL), 1)
                .setIngredient(6, Ingredient.of(Blocks.HOPPER.asItem()), 9)
                .setIngredient(7, Ingredient.of(Blocks.CHEST.asItem()), 2)
                .setIngredient(8, Ingredient.of(Items.WATER_BUCKET), 2)
                .setIngredient(9, Ingredient.of(Items.LAVA_BUCKET), 1)
                .unlockedBy("has_structure_builder", has(ModBlocks.STRUCTURE_BUILDER.get()))
                .save(pWriter, new ResourceLocation(CrusadersCraftableStructures.MOD_ID, "iron_farm"));
        new StructureBuilderRecipeBuilder(ModItem.MAGMA_FARM_STRUCTURE.get(), 1)
                .setIngredient(0, Ingredient.of(ModItem.COBBLESTONE_PLACER.get()),32)
                .setIngredient(1, Ingredient.of(ModItem.DIRT_PLACER.get()), 2)
                .setIngredient(2, Ingredient.of(Items.SWEET_BERRIES), 64)
                .setIngredient(3, Ingredient.of(Blocks.IRON_BLOCK.asItem()), 4)
                .setIngredient(4, Ingredient.of(Items.RAIL), 64)
                .setIngredient(5, Ingredient.of(Items.POWERED_RAIL), 6)
                .setIngredient(6, Ingredient.of(Items.REDSTONE), 10)
                .setIngredient(7, Ingredient.of(Blocks.PUMPKIN.asItem()), 1)
                .setIngredient(8, Ingredient.of(Blocks.HOPPER.asItem()), 3)
                .setIngredient(9, Ingredient.of(Blocks.CHEST.asItem()), 4)
                .unlockedBy("has_structure_builder", has(ModBlocks.STRUCTURE_BUILDER.get()))
                .save(pWriter, new ResourceLocation(CrusadersCraftableStructures.MOD_ID, "magma_farm"));



        new BlockCompressorRecipeBuilder(ModItem.COBBLESTONE_PLACER.get(), 1)
                .setIngredient(0, Ingredient.of(Items.COBBLESTONE),64)
                .unlockedBy("has_compressor", has(ModBlocks.BLOCK_COMPRESSOR.get()))
                .save(pWriter, new ResourceLocation(CrusadersCraftableStructures.MOD_ID, "compressed_cobble"));
        new BlockCompressorRecipeBuilder(ModItem.MAGMA_BLOCK_PLACER.get(), 1)
                .setIngredient(0, Ingredient.of(Items.MAGMA_BLOCK),64)
                .unlockedBy("has_compressor", has(ModBlocks.BLOCK_COMPRESSOR.get()))
                .save(pWriter, new ResourceLocation(CrusadersCraftableStructures.MOD_ID, "compressed_magma"));
        new BlockCompressorRecipeBuilder(ModItem.DIRT_PLACER.get(), 1)
                .setIngredient(0, Ingredient.of(Items.DIRT),64)
                .unlockedBy("has_compressor", has(ModBlocks.BLOCK_COMPRESSOR.get()))
                .save(pWriter, new ResourceLocation(CrusadersCraftableStructures.MOD_ID, "compressed_dirt"));
        new BlockCompressorRecipeBuilder(ModItem.BED_PLACER.get(), 1)
                .setIngredient(0, Ingredient.of(ItemTags.BEDS),4)
                .unlockedBy("has_compressor", has(ModBlocks.BLOCK_COMPRESSOR.get()))
                .save(pWriter, new ResourceLocation(CrusadersCraftableStructures.MOD_ID, "compressed_bed"));
        new BlockCompressorRecipeBuilder(ModItem.STONE_PLACER.get(), 1)
                .setIngredient(0, Ingredient.of(Items.STONE),64)
                .unlockedBy("has_compressor", has(ModBlocks.BLOCK_COMPRESSOR.get()))
                .save(pWriter, new ResourceLocation(CrusadersCraftableStructures.MOD_ID, "compressed_stone"));






    }
    private static ResourceLocation recipes(String name) {
        return new ResourceLocation("crusaderscraftablestructures", name);
    }


    protected static void oreSmelting(Consumer<FinishedRecipe> pFinishedRecipeConsumer, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult, float pExperience, int pCookingTIme, String pGroup) {
        oreCooking(pFinishedRecipeConsumer, RecipeSerializer.SMELTING_RECIPE, pIngredients, pCategory, pResult, pExperience, pCookingTIme, pGroup, "_from_smelting");
    }

    protected static void oreBlasting(Consumer<FinishedRecipe> pFinishedRecipeConsumer, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult, float pExperience, int pCookingTime, String pGroup) {
        oreCooking(pFinishedRecipeConsumer, RecipeSerializer.BLASTING_RECIPE, pIngredients, pCategory, pResult, pExperience, pCookingTime, pGroup, "_from_blasting");
    }

    protected static void oreCooking(Consumer<FinishedRecipe> pFinishedRecipeConsumer, RecipeSerializer<? extends AbstractCookingRecipe> pCookingSerializer, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult, float pExperience, int pCookingTime, String pGroup, String pRecipeName) {
        for(ItemLike itemlike : pIngredients) {
            SimpleCookingRecipeBuilder.generic(Ingredient.of(itemlike), pCategory, pResult,
                            pExperience, pCookingTime, pCookingSerializer)
                    .group(pGroup).unlockedBy(getHasName(itemlike), has(itemlike))
                    .save(pFinishedRecipeConsumer,  CrusadersCraftableStructures.MOD_ID + ":" + getItemName(pResult) + pRecipeName + "_" + getItemName(itemlike));
        }
    }

    private void removeRecipe(Consumer<FinishedRecipe> consumer, ResourceLocation recipeId) {
        consumer.accept(new FinishedRecipe() {
            @Override
            public void serializeRecipeData(com.google.gson.JsonObject json) {
                // No data — this marks it for removal
            }

            @Override
            public ResourceLocation getId() {
                return recipeId;
            }

            @Override
            public RecipeSerializer<?> getType() {
                return null; // Placeholder
            }

            @Override
            public JsonObject serializeAdvancement() {
                return null;
            }

            @Override
            public ResourceLocation getAdvancementId() {
                return null;
            }
        });
    }
}
