package tv.mapper.mapperbase.item;

import java.util.Map;

import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAssets;
import tv.mapper.mapperbase.MapperBase;
import tv.mapper.mapperbase.api.data.tags.BaseTags;

public class MB_Tiers
{
    public static final ToolMaterial STEEL_BASE_TIERS = new ToolMaterial(BlockTags.INCORRECT_FOR_IRON_TOOL, 1024, 7f, 2.5f, 8, BaseTags.Items.INGOTS_STEEL);

    public static final ArmorMaterial STEEL_ARMOR_MATERIAL = new ArmorMaterial(16, Map.of(ArmorType.BOOTS, 3, ArmorType.LEGGINGS, 5, ArmorType.CHESTPLATE, 7, ArmorType.HELMET, 2, ArmorType.BODY, 8), 9, SoundEvents.ARMOR_EQUIP_GENERIC, 0, 0, BaseTags.Items.INGOTS_STEEL, ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.fromNamespaceAndPath(MapperBase.MODID, "steel")));
}
