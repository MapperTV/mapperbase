package tv.mapper.mapperbase.api.block;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import tv.mapper.mapperbase.api.block.tools.ToolManager;
import tv.mapper.mapperbase.api.block.tools.ToolTiers;
import tv.mapper.mapperbase.api.block.tools.ToolTypes;

public class CustomFenceGateBlock extends FenceGateBlock implements ToolManager
{
    private ToolTiers tier;
    private ToolTypes tool;

    /** Gates take all their sounds from a kind of wood; this one is made for the gate alone. */
    private static WoodType sounds(SoundType sound, SoundEvent open, SoundEvent close)
    {
        return new WoodType("mapperbase", BlockSetType.IRON, sound, sound, close, open);
    }

    public CustomFenceGateBlock(Properties properties, SoundType sound, SoundEvent openSound, SoundEvent closeSound, ToolTypes tool)
    {
        super(sounds(sound, openSound, closeSound), properties);
        this.tool = tool;
        this.tier = ToolTiers.WOOD;
    }

    public CustomFenceGateBlock(Properties properties, SoundType sound, SoundEvent openSound, SoundEvent closeSound, ToolTypes tool, ToolTiers tier)
    {
        super(sounds(sound, openSound, closeSound), properties);
        this.tool = tool;
        this.tier = tier;
    }

    @Override
    public ToolTiers getTier()
    {
        return this.tier;
    }

    @Override
    public ToolTypes getTool()
    {
        return this.tool;
    }
}
