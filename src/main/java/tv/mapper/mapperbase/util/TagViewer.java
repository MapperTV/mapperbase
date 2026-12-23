package tv.mapper.mapperbase.util;

import java.util.List;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import tv.mapper.mapperbase.MapperBase;
import tv.mapper.mapperbase.config.MB_Config;

public class TagViewer implements ClientModInitializer
{
    @Override
    public void onInitializeClient()
    {
        if(!MB_Config.enableTagViewer)
            return;

        MapperBase.LOGGER.info("Tag Viewer enabled.");
        ItemTooltipCallback.EVENT.register((stack, context, type, lines) ->
        {
            if(Minecraft.getInstance().hasControlDown())
                lines.addAll(describe(stack));
        });
    }

    public static List<Component> describe(ItemStack stack)
    {
        List<Component> lines = new java.util.ArrayList<>(stack.tags().map(key -> line("Tag: " + key.location())).toList());
        lines.add(line(lines.isEmpty() ? "No tag found" : "Total tags: " + lines.size()));
        return lines;
    }

    private static Component line(String text)
    {
        return Component.literal(text).withStyle(ChatFormatting.DARK_GRAY, ChatFormatting.ITALIC);
    }
}
