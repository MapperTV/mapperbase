package tv.mapper.mapperbase.api.registry;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Function;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

/** Registers the blocks and items of one mod, and remembers them in order. */
public class Registrar
{
    private final String modid;
    private final List<Block> blocks = new ArrayList<>();
    private final List<Item> items = new ArrayList<>();

    public Registrar(String modid)
    {
        this.modid = modid;
    }

    private Identifier id(String name)
    {
        return Identifier.fromNamespaceAndPath(this.modid, name);
    }

    public <T extends Block> T block(String name, BlockBehaviour.Properties properties, Function<BlockBehaviour.Properties, T> maker)
    {
        ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, this.id(name));
        T block = Registry.register(BuiltInRegistries.BLOCK, key, maker.apply(properties.setId(key)));
        this.blocks.add(block);
        return block;
    }

    public <T extends Item> T item(String name, Item.Properties properties, Function<Item.Properties, T> maker)
    {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, this.id(name));
        T item = Registry.register(BuiltInRegistries.ITEM, key, maker.apply(properties.setId(key)));
        this.items.add(item);
        return item;
    }

    public Item item(String name)
    {
        return this.item(name, new Item.Properties(), Item::new);
    }

    /** The item of a block, under the same name. */
    public BlockItem blockItem(String name, Block block, Item.Properties properties)
    {
        return this.item(name, properties.useBlockDescriptionPrefix(), all -> new BlockItem(block, all));
    }

    public BlockItem blockItem(String name, Block block)
    {
        return this.blockItem(name, block, new Item.Properties());
    }

    /** A creative tab holding these items. */
    public void tab(String name, ItemLike icon, String title, List<? extends ItemLike> contents)
    {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, this.id(name), FabricCreativeModeTab.builder().icon(() -> new ItemStack(icon)).title(Component.translatable(title)).displayItems((parameters, output) -> contents.forEach(output::accept)).build());
    }

    public List<Block> blocks()
    {
        return Collections.unmodifiableList(this.blocks);
    }

    public List<Item> items()
    {
        return Collections.unmodifiableList(this.items);
    }
}
