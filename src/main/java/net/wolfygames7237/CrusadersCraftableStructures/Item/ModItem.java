package net.wolfygames7237.CrusadersCraftableStructures.Item;

import net.minecraft.world.item.*;
import net.wolfygames7237.CrusadersCraftableStructures.CrusadersCraftableStructures;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.wolfygames7237.CrusadersCraftableStructures.Item.structure.*;

public class ModItem {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, CrusadersCraftableStructures.MOD_ID);

    public static final RegistryObject<Item> COBBLESTONE_PLACER = ITEMS.register("cobblestone_placer",
                    () -> new StoneCompressedPlacerItem(new Item.Properties().stacksTo(16)));
    public static final RegistryObject<Item> MAGMA_BLOCK_PLACER = ITEMS.register("magma_block_placer",
            () -> new MagmaCompressedPlacerItem(new Item.Properties().stacksTo(16)));
    public static final RegistryObject<Item> DIRT_PLACER = ITEMS.register("dirt_placer",
            () -> new DirtCompressedPlacerItem(new Item.Properties().stacksTo(16)));
    public static final RegistryObject<Item> STONE_PLACER = ITEMS.register("stone_placer",
            () -> new NatstoneCompressedPlacerItem(new Item.Properties().stacksTo(16)));
    public static final RegistryObject<Item> OAK_LEAVES_PLACER = ITEMS.register("oak_leaves_placer",
            () -> new OakleavesCompressedPlacerItem(new Item.Properties().stacksTo(16)));
    public static final RegistryObject<Item> BED_PLACER = ITEMS.register("bed_placer",
            () -> new BedCompressedPlacerItem(new Item.Properties().stacksTo(4)));
    public static final RegistryObject<Item> MOB_FARM_STRUCTURE = ITEMS.register("mob_farm_structure",
            () -> new MobfarmCompressedPlacerCenteredItem(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> IRON_FARM_STRUCTURE = ITEMS.register("iron_farm_structure",
            () -> new IronfarmCompressedPlacerTopItem(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> SUGARCANE_FARM_STRUCTURE = ITEMS.register("sugarcane_farm_structure",
            () -> new SugarcanefarmCompressedPlacerItem(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> MAGMA_FARM_STRUCTURE = ITEMS.register("magma_farm_structure",
            () -> new MagmafarmCompressedPlacerCenteredItem(new Item.Properties().stacksTo(1)));


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
