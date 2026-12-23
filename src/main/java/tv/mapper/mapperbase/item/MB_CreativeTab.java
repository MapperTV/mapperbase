package tv.mapper.mapperbase.item;

import java.util.List;

import tv.mapper.mapperbase.block.MB_Blocks;

public class MB_CreativeTab
{
    public static void init()
    {
        MB_Items.REGISTRAR.tab("mapperbase_tab", MB_Items.STEEL_INGOT, "itemGroup.mapperbase", List.of(MB_Blocks.STEEL_BLOCK, MB_Blocks.STEEL_STAIRS, MB_Blocks.STEEL_SLAB, MB_Blocks.STEEL_WALL, MB_Blocks.STEEL_PRESSURE_PLATE, MB_Blocks.STEEL_FENCE, MB_Blocks.STEEL_FENCE_GATE, MB_Blocks.STEEL_BUTTON, MB_Blocks.RAW_STEEL_BLOCK, MB_Items.STEEL_INGOT, MB_Items.STEEL_NUGGET, MB_Items.RAW_STEEL, MB_Items.PIG_IRON_CHUNK, MB_Items.STEEL_ROD, MB_Items.STEEL_PLATE, MB_Items.STEEL_AXE, MB_Items.STEEL_PICKAXE, MB_Items.STEEL_SHOVEL, MB_Items.STEEL_HOE, MB_Items.STEEL_SWORD, MB_Items.STEEL_HELMET, MB_Items.STEEL_CHESTPLATE, MB_Items.STEEL_LEGGINGS, MB_Items.STEEL_BOOTS, MB_Items.STEEL_HORSE_ARMOR, MB_Items.RIVET, MB_Items.FLATTER_HAMMER, MB_Items.REINFORCED_FLATTER_HAMMER, MB_Items.IRON_ROD, MB_Items.IRON_PLATE));
    }
}
