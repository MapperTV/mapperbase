package tv.mapper.mapperbase.api.data.tags;

import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import tv.mapper.mapperbase.MapperBase;

public class BaseTags
{
    public static class Items
    {
        public static final TagKey<Item> RODS = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "rods"));
        public static final TagKey<Item> PLATES = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "plates"));
        public static final TagKey<Item> FLATTER_HAMMERS = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MapperBase.MODID, "flatter_hammers"));

        public static final TagKey<Item> INGOTS_STEEL = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "ingots/steel"));
        public static final TagKey<Item> NUGGETS_STEEL = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "nuggets/steel"));
        public static final TagKey<Item> STORAGE_BLOCKS_STEEL = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "storage_blocks/steel"));
        public static final TagKey<Item> STORAGE_BLOCKS_RAW_STEEL = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "storage_blocks/raw_steel"));
        public static final TagKey<Item> RODS_STEEL = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "rods/steel"));
        public static final TagKey<Item> PLATES_STEEL = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "plates/steel"));

        public static final TagKey<Item> PLATES_IRON = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "plates/iron"));
        public static final TagKey<Item> RODS_IRON = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "rods/iron"));

        public static final TagKey<Item> AXES_STEEL = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "axes/steel"));
        public static final TagKey<Item> PICKAXES_KEY = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "pickaxes/steel"));
        public static final TagKey<Item> SHOVELS_STEEL = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "shovels/steel"));
        public static final TagKey<Item> HOES_STEEL = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "hoes/steel"));
        public static final TagKey<Item> SWORDS_STEEL = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "swords/steel"));
        public static final TagKey<Item> HELMETS_STEEL = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "helmets/steel"));
        public static final TagKey<Item> CHESTPLATE_STEEL = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "chestplates/steel"));
        public static final TagKey<Item> LEGGINGS_STEEL = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "leggings/steel"));
        public static final TagKey<Item> BOOTS_STEEL = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "boots/steel"));
    }

    public static class Blocks
    {
        public static final TagKey<Block> NEEDS_STEEL_TOOL = TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath("c", "needs_steel_tool"));
        public static final TagKey<Block> INCORRECT_FOR_STEEL_TOOL = TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath("c", "incorrect_for_steel_tool"));

        public static final TagKey<Block> STORAGE_BLOCKS_STEEL = TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath("c", "storage_blocks/steel"));
        public static final TagKey<Block> STORAGE_BLOCKS_RAW_STEEL = TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath("c", "storage_blocks/raw_steel"));
    }
    
}
