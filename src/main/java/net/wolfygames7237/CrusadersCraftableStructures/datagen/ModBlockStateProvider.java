package net.wolfygames7237.CrusadersCraftableStructures.datagen;

import net.minecraft.data.PackOutput;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.wolfygames7237.CrusadersCraftableStructures.CrusadersCraftableStructures;
import net.wolfygames7237.CrusadersCraftableStructures.blocks.ModBlocks;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, CrusadersCraftableStructures.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {

        horizontalBlock(ModBlocks.STRUCTURE_BUILDER.get(),
                new ModelFile.UncheckedModelFile(modLoc("block/structure_builder")));
        horizontalBlock(ModBlocks.BLOCK_COMPRESSOR.get(),
                new ModelFile.UncheckedModelFile(modLoc("block/block_compressor")));
    }

}
