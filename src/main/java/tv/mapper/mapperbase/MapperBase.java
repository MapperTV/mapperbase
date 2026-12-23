package tv.mapper.mapperbase;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import tv.mapper.mapperbase.block.MB_Blocks;
import tv.mapper.mapperbase.config.MB_Config;
import tv.mapper.mapperbase.item.MB_CreativeTab;
import tv.mapper.mapperbase.item.MB_Items;

public class MapperBase implements ModInitializer
{
    public static final String MODID = "mapperbase";
    public static final Logger LOGGER = LogUtils.getLogger();

    @Override
    public void onInitialize()
    {
        MB_Config.load();
        MB_Blocks.init();
        MB_Items.init();
        MB_CreativeTab.init();

        addToTab(CreativeModeTabs.TOOLS_AND_UTILITIES, MB_Items.STEEL_SHOVEL, MB_Items.STEEL_PICKAXE, MB_Items.STEEL_AXE, MB_Items.STEEL_HOE);
        addToTab(CreativeModeTabs.COMBAT, MB_Items.STEEL_SWORD, MB_Items.STEEL_HELMET, MB_Items.STEEL_CHESTPLATE, MB_Items.STEEL_LEGGINGS, MB_Items.STEEL_BOOTS);
        addToTab(CreativeModeTabs.INGREDIENTS, MB_Items.PIG_IRON_CHUNK, MB_Items.RAW_STEEL, MB_Items.STEEL_INGOT, MB_Items.STEEL_NUGGET);

        LootTableEvents.MODIFY.register((key, table, source, registries) ->
        {
            if(key != BuiltInLootTables.SIMPLE_DUNGEON)
                return;

            table.withPool(sometimes(MB_Items.STEEL_INGOT, 0.15f));
            table.withPool(sometimes(MB_Items.STEEL_NUGGET, 0.4f));
            table.withPool(sometimes(MB_Items.STEEL_HORSE_ARMOR, 0.1f));
        });
    }

    private static void addToTab(ResourceKey<CreativeModeTab> tab, Item... items)
    {
        CreativeModeTabEvents.modifyOutputEvent(tab).register(output ->
        {
            for(Item item : items)
                output.accept(item);
        });
    }

    private static LootPool.Builder sometimes(Item item, float chance)
    {
        return LootPool.lootPool().add(LootItem.lootTableItem(item)).when(LootItemRandomChanceCondition.randomChance(chance));
    }
}
