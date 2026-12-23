package tv.mapper.mapperbase.block;

import tv.mapper.mapperbase.api.registry.Registrar;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import tv.mapper.mapperbase.MapperBase;
import tv.mapper.mapperbase.api.block.CustomBlock;
import tv.mapper.mapperbase.api.block.CustomButtonBlock;
import tv.mapper.mapperbase.api.block.CustomFenceBlock;
import tv.mapper.mapperbase.api.block.CustomFenceGateBlock;
import tv.mapper.mapperbase.api.block.CustomPressurePlateBlock;
import tv.mapper.mapperbase.api.block.CustomSlabBlock;
import tv.mapper.mapperbase.api.block.CustomStairBlock;
import tv.mapper.mapperbase.api.block.CustomWallBlock;
import tv.mapper.mapperbase.api.block.tools.ToolTiers;
import tv.mapper.mapperbase.api.block.tools.ToolTypes;

public class MB_Blocks
{
    /** New ones each time: a block writes its name in them. */
    private static Properties metal()
    {
        return BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY).destroyTime(1.5f).explosionResistance(1.5f).requiresCorrectToolForDrops().sound(SoundType.LANTERN);
    }

    public static final Registrar REGISTRAR = new Registrar(MapperBase.MODID);

    public static final CustomBlock STEEL_BLOCK = REGISTRAR.block("steel_block", metal(), properties -> new CustomBlock(properties, ToolTypes.PICKAXE, ToolTiers.STONE));
    public static final BlockItem STEEL_BLOCK_ITEM = REGISTRAR.blockItem("steel_block", STEEL_BLOCK);
    public static final CustomStairBlock STEEL_STAIRS = REGISTRAR.block("steel_stairs", metal(), properties -> new CustomStairBlock(STEEL_BLOCK.defaultBlockState(), properties, ToolTypes.PICKAXE, ToolTiers.STONE));
    public static final BlockItem STEEL_STAIRS_ITEM = REGISTRAR.blockItem("steel_stairs", STEEL_STAIRS);
    public static final CustomSlabBlock STEEL_SLAB = REGISTRAR.block("steel_slab", metal(), properties -> new CustomSlabBlock(properties, ToolTypes.PICKAXE, ToolTiers.STONE));
    public static final BlockItem STEEL_SLAB_ITEM = REGISTRAR.blockItem("steel_slab", STEEL_SLAB);
    public static final CustomWallBlock STEEL_WALL = REGISTRAR.block("steel_wall", metal(), properties -> new CustomWallBlock(properties, ToolTypes.PICKAXE, ToolTiers.STONE));
    public static final BlockItem STEEL_WALL_ITEM = REGISTRAR.blockItem("steel_wall", STEEL_WALL);
    public static final CustomPressurePlateBlock STEEL_PRESSURE_PLATE = REGISTRAR.block("steel_pressure_plate", metal(), properties -> new CustomPressurePlateBlock(BlockSetType.IRON, properties, ToolTypes.PICKAXE, ToolTiers.STONE));
    public static final BlockItem STEEL_PRESSURE_PLATE_ITEM = REGISTRAR.blockItem("steel_pressure_plate", STEEL_PRESSURE_PLATE);
    public static final CustomFenceBlock STEEL_FENCE = REGISTRAR.block("steel_fence", metal(), properties -> new CustomFenceBlock(properties, ToolTypes.PICKAXE, ToolTiers.STONE));
    public static final BlockItem STEEL_FENCE_ITEM = REGISTRAR.blockItem("steel_fence", STEEL_FENCE);
    public static final CustomFenceGateBlock STEEL_FENCE_GATE = REGISTRAR.block("steel_fence_gate", metal(), properties -> new CustomFenceGateBlock(properties, SoundType.LANTERN, SoundEvents.IRON_TRAPDOOR_OPEN, SoundEvents.IRON_TRAPDOOR_CLOSE, ToolTypes.PICKAXE, ToolTiers.STONE));
    public static final BlockItem STEEL_FENCE_GATE_ITEM = REGISTRAR.blockItem("steel_fence_gate", STEEL_FENCE_GATE);
    public static final CustomButtonBlock STEEL_BUTTON = REGISTRAR.block("steel_button", BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY).sound(SoundType.LANTERN).noCollision().strength(0.5F).pushReaction(PushReaction.POPPED), properties -> new CustomButtonBlock(BlockSetType.IRON, 20, properties, ToolTypes.PICKAXE));
    public static final BlockItem STEEL_BUTTON_ITEM = REGISTRAR.blockItem("steel_button", STEEL_BUTTON);
    public static final CustomBlock RAW_STEEL_BLOCK = REGISTRAR.block("raw_steel_block", Block.Properties.of().sound(SoundType.DEEPSLATE).mapColor(MapColor.COLOR_GRAY).strength(1.5F, 6.0F), properties -> new CustomBlock(properties, ToolTypes.PICKAXE, ToolTiers.STONE));
    public static final BlockItem RAW_STEEL_BLOCK_ITEM = REGISTRAR.blockItem("raw_steel_block", RAW_STEEL_BLOCK);


    public static void init()
    {}
}
