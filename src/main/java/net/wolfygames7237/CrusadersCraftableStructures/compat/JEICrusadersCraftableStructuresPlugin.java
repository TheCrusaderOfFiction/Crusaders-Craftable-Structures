package net.wolfygames7237.CrusadersCraftableStructures.compat;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IGuiHandlerRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeManager;
import net.wolfygames7237.CrusadersCraftableStructures.CrusadersCraftableStructures;
import net.wolfygames7237.CrusadersCraftableStructures.recipe.BlockCompressorRecipe;
import net.wolfygames7237.CrusadersCraftableStructures.recipe.StructureBuilderRecipe;
import net.wolfygames7237.CrusadersCraftableStructures.screen.BlockCompressorScreen;
import net.wolfygames7237.CrusadersCraftableStructures.screen.StructureBuilderScreen;

import java.util.List;

@JeiPlugin
public class JEICrusadersCraftableStructuresPlugin implements IModPlugin {

    @Override
    public ResourceLocation getPluginUid() {
        return new ResourceLocation(CrusadersCraftableStructures.MOD_ID, "jei_plugin");
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        registration.addRecipeCategories(new BlockCompressorRecipeCategory(
                registration.getJeiHelpers().getGuiHelper()));
        registration.addRecipeCategories(new StructureBuilderRecipeCategory(
                registration.getJeiHelpers().getGuiHelper()));
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        RecipeManager recipeManager = Minecraft.getInstance().level.getRecipeManager();
        List<BlockCompressorRecipe> compressingRecipes = recipeManager.getAllRecipesFor(BlockCompressorRecipe.Type);
        registration.addRecipes(BlockCompressorRecipeCategory.COMPRESSOR_TYPE, compressingRecipes);
        List<StructureBuilderRecipe> structureRecipes = recipeManager.getAllRecipesFor(StructureBuilderRecipe.Type);
        registration.addRecipes(StructureBuilderRecipeCategory.STRUCTURE_TYPE, structureRecipes);
    }

    @Override
    public void registerGuiHandlers(IGuiHandlerRegistration registration) {
        registration.addRecipeClickArea(BlockCompressorScreen.class, 100, 33, 30, 10,
                BlockCompressorRecipeCategory.COMPRESSOR_TYPE);
        registration.addRecipeClickArea(StructureBuilderScreen.class, 100, 33, 30, 10,
                StructureBuilderRecipeCategory.STRUCTURE_TYPE);
    }
}
