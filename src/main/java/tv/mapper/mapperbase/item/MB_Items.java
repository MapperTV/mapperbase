package tv.mapper.mapperbase.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.ArmorType;
import tv.mapper.mapperbase.MapperBase;
import tv.mapper.mapperbase.api.registry.Registrar;


public class MB_Items
{
    // Registries
    public static final Registrar REGISTRAR = new Registrar(MapperBase.MODID);

    public static final Item STEEL_INGOT = REGISTRAR.item("steel_ingot");
    public static final Item STEEL_NUGGET = REGISTRAR.item("steel_nugget");
    public static final Item RAW_STEEL = REGISTRAR.item("raw_steel");
    public static final Item PIG_IRON_CHUNK = REGISTRAR.item("pig_iron_chunk");
    public static final Item STEEL_ROD = REGISTRAR.item("steel_rod");
    public static final Item STEEL_PLATE = REGISTRAR.item("steel_plate");

    public static final Item RIVET = REGISTRAR.item("rivet");
    public static final FlatterHammerItem FLATTER_HAMMER = REGISTRAR.item("flatter_hammer", new Item.Properties().durability(127), FlatterHammerItem::new);
    public static final FlatterHammerItem REINFORCED_FLATTER_HAMMER = REGISTRAR.item("reinforced_flatter_hammer", new Item.Properties().durability(511), FlatterHammerItem::new);
    public static final Item IRON_PLATE = REGISTRAR.item("iron_plate");
    public static final Item IRON_ROD = REGISTRAR.item("iron_rod");

    // Steel tools
    public static final Item STEEL_SWORD = REGISTRAR.item("steel_sword", new Item.Properties().sword(MB_Tiers.STEEL_BASE_TIERS, 3f, -2.4f), Item::new);
    public static final Item STEEL_AXE = REGISTRAR.item("steel_axe", new Item.Properties().axe(MB_Tiers.STEEL_BASE_TIERS, 6f, -3f), Item::new);
    public static final Item STEEL_PICKAXE = REGISTRAR.item("steel_pickaxe", new Item.Properties().pickaxe(MB_Tiers.STEEL_BASE_TIERS, 1f, -2.8f), Item::new);
    public static final Item STEEL_SHOVEL = REGISTRAR.item("steel_shovel", new Item.Properties().shovel(MB_Tiers.STEEL_BASE_TIERS, 1.5f, -3f), Item::new);
    public static final Item STEEL_HOE = REGISTRAR.item("steel_hoe", new Item.Properties().hoe(MB_Tiers.STEEL_BASE_TIERS, -2f, -1f), Item::new);

    public static final Item STEEL_HELMET = REGISTRAR.item("steel_helmet", new Item.Properties().humanoidArmor(MB_Tiers.STEEL_ARMOR_MATERIAL, ArmorType.HELMET).durability(121), Item::new);
    public static final Item STEEL_CHESTPLATE = REGISTRAR.item("steel_chestplate", new Item.Properties().humanoidArmor(MB_Tiers.STEEL_ARMOR_MATERIAL, ArmorType.CHESTPLATE).durability(256), Item::new);
    public static final Item STEEL_LEGGINGS = REGISTRAR.item("steel_leggings", new Item.Properties().humanoidArmor(MB_Tiers.STEEL_ARMOR_MATERIAL, ArmorType.LEGGINGS).durability(225), Item::new);
    public static final Item STEEL_BOOTS = REGISTRAR.item("steel_boots", new Item.Properties().humanoidArmor(MB_Tiers.STEEL_ARMOR_MATERIAL, ArmorType.BOOTS).durability(169), Item::new);

    public static final Item STEEL_HORSE_ARMOR = REGISTRAR.item("steel_horse_armor", new Item.Properties().horseArmor(MB_Tiers.STEEL_ARMOR_MATERIAL).stacksTo(1), Item::new);

    public static void init()
    {}
}
