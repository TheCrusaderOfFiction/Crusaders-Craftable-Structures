package net.wolfygames7237.CrusadersCraftableStructures.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.wolfygames7237.CrusadersCraftableStructures.blocks.ModBlocks;
import net.wolfygames7237.CrusadersCraftableStructures.CrusadersCraftableStructures;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagGenerator extends BlockTagsProvider {
    public ModBlockTagGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, CrusadersCraftableStructures.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {

        this.tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.STRUCTURE_BUILDER.get(),
                        ModBlocks.BLOCK_COMPRESSOR.get()
                        );

        this.tag(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.STRUCTURE_BUILDER.get(),
                        ModBlocks.BLOCK_COMPRESSOR.get());


    }
}
