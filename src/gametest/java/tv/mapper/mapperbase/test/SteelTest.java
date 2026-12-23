package tv.mapper.mapperbase.test;

import java.util.List;
import java.util.Objects;

import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestServerContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestSingleplayerContext;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.locale.Language;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import tv.mapper.mapperbase.block.MB_Blocks;
import tv.mapper.mapperbase.item.MB_Items;
import tv.mapper.mapperbase.util.TagViewer;

/** Places the blocks, wears the armor, crafts with the hammer and opens dungeon chests. */
public class SteelTest implements FabricClientGameTest
{
    private static final BlockPos SPOT = new BlockPos(0, -60, 0);

    @Override
    public void runTest(ClientGameTestContext context)
    {
        try(TestSingleplayerContext world = context.worldBuilder().create())
        {
            TestServerContext server = world.getServer();
            server.runCommand("gamemode creative @a");
            server.runCommand("time set noon");
            server.runCommand("tp @a 8 -60 8 180 30");
            context.waitTicks(5);
            server.runOnServer(this::place);
            server.runOnServer(this::hammer);
            server.runOnServer(this::dungeon);
            server.runOnServer(this::wear);
            context.runOnClient(client ->
            {
                for(Item item : MB_Items.REGISTRAR.items())
                    check(Language.getInstance().has(item.getDescriptionId()), item + " has no name");
                check(TagViewer.describe(new ItemStack(MB_Items.STEEL_INGOT)).size() > 1, "The steel ingot has no tag");
            });
            context.waitTicks(40);
            server.runOnServer(level -> level.overworld().getAllEntities().forEach(entity -> check(!(entity instanceof ArmorStand stand) || stand.getArmorValue() == 17, "Steel armor does not protect")));
            context.takeScreenshot("steel");
        }
    }

    private void place(MinecraftServer server)
    {
        var player = server.getPlayerList().getPlayers().getFirst();
        var level = server.overworld();
        long recipes = server.getRecipeManager().getRecipes().stream().filter(recipe -> recipe.id().identifier().getNamespace().equals("mapperbase")).count();
        check(recipes == 33, recipes + " recipes");
        int count = 0;
        for(Block block : MB_Blocks.REGISTRAR.blocks())
        {
            BlockPos at = SPOT.offset(count++ * 2, 0, 0);
            player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(block));
            player.gameMode.useItemOn(player, level, player.getMainHandItem(), InteractionHand.MAIN_HAND, new BlockHitResult(Vec3.atCenterOf(at.below()).add(0, 0.5, 0), Direction.UP, at.below(), false));
            check(level.getBlockState(at).is(block), block + " was not placed");
            List<ItemStack> drops = Block.getDrops(block.defaultBlockState(), level, at, null, null, new ItemStack(Items.IRON_PICKAXE));
            check(drops.size() == 1 && drops.getFirst().is(block.asItem()), block + " drops " + drops);
        }
        check(new ItemStack(Items.STONE_PICKAXE).isCorrectToolForDrops(MB_Blocks.STEEL_BLOCK.defaultBlockState()), "Stone does not mine steel");
        check(!new ItemStack(Items.WOODEN_PICKAXE).isCorrectToolForDrops(MB_Blocks.STEEL_BLOCK.defaultBlockState()), "Wood mines steel");
    }

    private void hammer(MinecraftServer server)
    {
        CraftingInput grid = CraftingInput.of(2, 1, List.of(new ItemStack(Items.IRON_INGOT), new ItemStack(MB_Items.FLATTER_HAMMER)));
        var recipe = server.getRecipeManager().getRecipeFor(RecipeType.CRAFTING, grid, server.overworld()).orElseThrow(() -> new AssertionError("No recipe for an iron plate")).value();
        check(recipe.assemble(grid).is(MB_Items.IRON_PLATE), "It makes " + recipe.assemble(grid));
        ItemStack left = recipe.getRemainingItems(grid).get(1);
        check(left.is(MB_Items.FLATTER_HAMMER) && left.getDamageValue() == 1, "It leaves " + left);
    }

    private void dungeon(MinecraftServer server)
    {
        var level = server.overworld();
        LootParams params = new LootParams.Builder(level).withParameter(LootContextParams.ORIGIN, Vec3.atCenterOf(SPOT)).create(LootContextParamSets.CHEST);
        var table = server.reloadableRegistries().getLootTable(BuiltInLootTables.SIMPLE_DUNGEON);
        int[] found = new int[3];
        for(int chest = 0; chest < 400; chest++)
            for(ItemStack stack : table.getRandomItems(params, chest))
            {
                if(stack.is(MB_Items.STEEL_NUGGET)) found[0]++;
                if(stack.is(MB_Items.STEEL_INGOT)) found[1]++;
                if(stack.is(MB_Items.STEEL_HORSE_ARMOR)) found[2]++;
            }
        check(found[0] > found[1] && found[1] > found[2] && found[2] > 0, "400 dungeon chests hold " + found[0] + " nuggets, " + found[1] + " ingots, " + found[2] + " horse armors");
    }

    private void wear(MinecraftServer server)
    {
        var level = server.overworld();
        var stand = Objects.requireNonNull(net.minecraft.world.entity.EntityTypes.ARMOR_STAND.create(level, net.minecraft.world.entity.EntitySpawnReason.COMMAND));
        stand.snapTo(8, -60, 4, 0, 0);
        stand.setItemSlot(EquipmentSlot.HEAD, new ItemStack(MB_Items.STEEL_HELMET));
        stand.setItemSlot(EquipmentSlot.CHEST, new ItemStack(MB_Items.STEEL_CHESTPLATE));
        stand.setItemSlot(EquipmentSlot.LEGS, new ItemStack(MB_Items.STEEL_LEGGINGS));
        stand.setItemSlot(EquipmentSlot.FEET, new ItemStack(MB_Items.STEEL_BOOTS));
        level.addFreshEntity(stand);
        var horse = Objects.requireNonNull(net.minecraft.world.entity.EntityTypes.HORSE.create(level, net.minecraft.world.entity.EntitySpawnReason.COMMAND));
        horse.snapTo(10, -60, 4, 0, 0);
        horse.setNoAi(true);
        horse.setItemSlot(EquipmentSlot.BODY, new ItemStack(MB_Items.STEEL_HORSE_ARMOR));
        level.addFreshEntity(horse);
    }

    private static void check(boolean holds, String otherwise)
    {
        if(!holds)
            throw new AssertionError(otherwise);
    }
}
