package net.chaolux.lendersdelight.registry.block;

import com.tterrag.registrate.Registrate;
import com.tterrag.registrate.util.entry.BlockEntry;
import net.chaolux.lendersdelight.LendersDelight;
import net.chaolux.lendersdelight.coomon.block.*;
import net.chaolux.lendersdelight.registry.item.ModItems;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import vectorwing.farmersdelight.common.block.PieBlock;

public class ModBlocks {
    public static final Registrate REGISTRATE;
    public static final BlockEntry<PieBlock> CRYSTALLIZED_CORAL_PIE;
    public static final BlockEntry<Block> WHITE_MARBLE;
    public static final BlockEntry<Block> WHITE_MARBLE_BRICKS;
    public static final BlockEntry<EternalLeavesBlock> ETERNAL_LEAVES;
    public static final BlockEntry<PulsatingCraftingTableBlock> PULSATING_CRAFTING_TABLE;
    public static final BlockEntry<EdibleMeatBlock> EDIBLE_MEAT_BLOCK;
    public static final BlockEntry<HungerBlock> HUNGER_BLOCK;
    public static final BlockEntry<WallMushroomBlock> PALE_WALL_MUSHROOM;
    public static final BlockEntry<WallMushroomBlock> CRIMSON_WALL_MUSHROOM;
    public static final BlockEntry<FaceBlock> FACE_HAPPY;
    public static final BlockEntry<FaceBlock> FACE_ANGRY;
    public static final BlockEntry<FaceBlock> FACE_SAD;
    public static final BlockEntry<FaceBlock> FACE_FEARFUL;
    public static final BlockEntry<FaceBlock> FACE_NEUTRAL;
    public static final BlockEntry<Block> PASTEL_WHITE_STONE;
    public static final BlockEntry<Block> PASTEL_ORANGE_STONE;
    public static final BlockEntry<Block> PASTEL_MAGENTA_STONE;
    public static final BlockEntry<Block> PASTEL_LIGHT_BLUE_STONE;
    public static final BlockEntry<Block> PASTEL_YELLOW_STONE;
    public static final BlockEntry<Block> PASTEL_LIME_STONE;
    public static final BlockEntry<Block> PASTEL_PINK_STONE;
    public static final BlockEntry<Block> PASTEL_GRAY_STONE;
    public static final BlockEntry<Block> PASTEL_LIGHT_GRAY_STONE;
    public static final BlockEntry<Block> PASTEL_CYAN_STONE;
    public static final BlockEntry<Block> PASTEL_PURPLE_STONE;
    public static final BlockEntry<Block> PASTEL_BLUE_STONE;
    public static final BlockEntry<Block> PASTEL_BROWN_STONE;
    public static final BlockEntry<Block> PASTEL_GREEN_STONE;
    public static final BlockEntry<Block> PASTEL_RED_STONE;
    public static final BlockEntry<Block> PASTEL_BLACK_STONE;

    private static BlockEntry<WallMushroomBlock> wallMushroom(String string,Block block) {
        return REGISTRATE.block(string,WallMushroomBlock::new).initialProperties(() -> block).properties(properties -> properties.noOcclusion().instabreak()).blockstate((blockPieBlockDataGenContext, registrateBlockstateProvider) -> {}).item().model((itemBlockItemDataGenContext, registrateItemModelProvider) -> {}).build().register();
    }

    private static BlockEntry<FaceBlock> face(String string) {
        return REGISTRATE.block(string,FaceBlock::new).initialProperties(() -> Blocks.STONE_BRICKS).blockstate((blockPieBlockDataGenContext, registrateBlockstateProvider) -> {}).simpleItem().register();
    }

    private static BlockEntry<Block> pastelStone(String string) {
        return REGISTRATE.block(string,Block::new).initialProperties(() -> Blocks.STONE).simpleItem().register();
    }

    public static void register() {

    }

    static {
        REGISTRATE= LendersDelight.registrate();
        CRYSTALLIZED_CORAL_PIE = REGISTRATE.block("crystallized_coral_pie", properties -> new PieBlock(BlockBehaviour.Properties.copy(Blocks.CAKE).noLootTable(), () -> ModItems.CRYSTALLIZED_CORAL_PIE_SLICE.get())).blockstate((blockPieBlockDataGenContext, registrateBlockstateProvider) -> {}).register();
        WHITE_MARBLE=REGISTRATE.block("white_marble",Block::new).initialProperties(() -> Blocks.CALCITE).properties(properties -> properties.strength(1.5f,6.0f)).simpleItem().register();
        WHITE_MARBLE_BRICKS=REGISTRATE.block("white_marble_bricks",Block::new).initialProperties(() -> Blocks.STONE_BRICKS).simpleItem().register();
        ETERNAL_LEAVES=REGISTRATE.block("eternal_leaves",EternalLeavesBlock::new).initialProperties(() -> Blocks.OAK_LEAVES).properties(properties -> properties.noOcclusion()).blockstate((blockPieBlockDataGenContext, registrateBlockstateProvider) -> {}).simpleItem().register();
        PULSATING_CRAFTING_TABLE=REGISTRATE.block("pulsating_crafting_table", PulsatingCraftingTableBlock::new).initialProperties(() -> Blocks.CRAFTING_TABLE).properties(properties -> properties.strength(3.0f).lightLevel(blockState -> 7)).blockstate((blockPieBlockDataGenContext, registrateBlockstateProvider) -> {}).simpleItem().register();
        EDIBLE_MEAT_BLOCK=REGISTRATE.block("edible_meat_block", EdibleMeatBlock::new).initialProperties(() -> Blocks.WHITE_WOOL).properties(properties -> properties.strength(0.5f).noOcclusion().noLootTable()).blockstate((blockPieBlockDataGenContext, registrateBlockstateProvider) -> {}).simpleItem().register();
        HUNGER_BLOCK=REGISTRATE.block("hunger_block", HungerBlock::new).initialProperties(() -> Blocks.STONE_BRICKS).properties(properties -> properties.strength(1.0f).lightLevel(blockState -> 4)).blockstate((blockPieBlockDataGenContext, registrateBlockstateProvider) -> {}).simpleItem().register();
        PALE_WALL_MUSHROOM=wallMushroom("pale_wall_mushroom",Blocks.BROWN_MUSHROOM);
        CRIMSON_WALL_MUSHROOM=wallMushroom("crimson_wall_mushroom",Blocks.BROWN_MUSHROOM);
        FACE_HAPPY=face("face_happy");
        FACE_ANGRY=face("face_angry");
        FACE_SAD=face("face_sad");
        FACE_FEARFUL=face("face_fearful");
        FACE_NEUTRAL=face("face_neutral");
        PASTEL_WHITE_STONE=pastelStone("pastel_white_stone");
        PASTEL_ORANGE_STONE=pastelStone("pastel_orange_stone");
        PASTEL_MAGENTA_STONE=pastelStone("pastel_magenta_stone");
        PASTEL_LIGHT_BLUE_STONE=pastelStone("pastel_light_blue_stone");
        PASTEL_YELLOW_STONE=pastelStone("pastel_yellow_stone");
        PASTEL_LIME_STONE=pastelStone("pastel_lime_stone");
        PASTEL_PINK_STONE=pastelStone("pastel_pink_stone");
        PASTEL_GRAY_STONE=pastelStone("pastel_gray_stone");
        PASTEL_LIGHT_GRAY_STONE=pastelStone("pastel_light_gray_stone");
        PASTEL_CYAN_STONE=pastelStone("pastel_cyan_stone");
        PASTEL_PURPLE_STONE=pastelStone("pastel_purple_stone");
        PASTEL_BLUE_STONE=pastelStone("pastel_blue_stone");
        PASTEL_BROWN_STONE=pastelStone("pastel_brown_stone");
        PASTEL_GREEN_STONE=pastelStone("pastel_green_stone");
        PASTEL_RED_STONE=pastelStone("pastel_red_stone");
        PASTEL_BLACK_STONE=pastelStone("pastel_black_stone");
    }
}
