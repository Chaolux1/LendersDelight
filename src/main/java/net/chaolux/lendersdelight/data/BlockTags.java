package net.chaolux.lendersdelight.data;

import com.github.L_Ender.cataclysm.init.ModBlocks;
import net.chaolux.lendersdelight.registry.tag.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;

import javax.annotation.Nullable;
import java.util.concurrent.CompletableFuture;

public class BlockTags extends BlockTagsProvider {
    public BlockTags(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> providerCompletableFuture, @Nullable ExistingFileHelper existingFileHelper) {
        super(packOutput,providerCompletableFuture,"lendersdelight",existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(ModTags.Blocks.HEAT_SOURCES).add(ModBlocks.ALTAR_OF_FIRE.get());
        tag(ModTags.Blocks.TRAY_HEAT_SOURCES).add(ModBlocks.IGNITIUM_BLOCK.get());
        tag(net.minecraft.tags.BlockTags.MINEABLE_WITH_HOE).add(net.chaolux.lendersdelight.registry.block.ModBlocks.ETERNAL_LEAVES.get(), net.chaolux.lendersdelight.registry.block.ModBlocks.PALE_WALL_MUSHROOM.get(), net.chaolux.lendersdelight.registry.block.ModBlocks.CRIMSON_WALL_MUSHROOM.get());
        tag(net.minecraft.tags.BlockTags.MINEABLE_WITH_PICKAXE).add(net.chaolux.lendersdelight.registry.block.ModBlocks.WHITE_MARBLE.get(),net.chaolux.lendersdelight.registry.block.ModBlocks.WHITE_MARBLE_BRICKS.get(),net.chaolux.lendersdelight.registry.block.ModBlocks.PULSATING_CRAFTING_TABLE.get(),net.chaolux.lendersdelight.registry.block.ModBlocks.EDIBLE_MEAT_BLOCK.get(),net.chaolux.lendersdelight.registry.block.ModBlocks.HUNGER_BLOCK.get(),net.chaolux.lendersdelight.registry.block.ModBlocks.FACE_HAPPY.get(),net.chaolux.lendersdelight.registry.block.ModBlocks.FACE_ANGRY.get(),net.chaolux.lendersdelight.registry.block.ModBlocks.FACE_SAD.get(),net.chaolux.lendersdelight.registry.block.ModBlocks.FACE_FEARFUL.get(),net.chaolux.lendersdelight.registry.block.ModBlocks.FACE_NEUTRAL.get(),net.chaolux.lendersdelight.registry.block.ModBlocks.PASTEL_WHITE_STONE.get(),net.chaolux.lendersdelight.registry.block.ModBlocks.PASTEL_ORANGE_STONE.get(),net.chaolux.lendersdelight.registry.block.ModBlocks.PASTEL_MAGENTA_STONE.get(),net.chaolux.lendersdelight.registry.block.ModBlocks.PASTEL_LIGHT_BLUE_STONE.get(),net.chaolux.lendersdelight.registry.block.ModBlocks.PASTEL_YELLOW_STONE.get(),net.chaolux.lendersdelight.registry.block.ModBlocks.PASTEL_LIME_STONE.get(),net.chaolux.lendersdelight.registry.block.ModBlocks.PASTEL_PINK_STONE.get(),net.chaolux.lendersdelight.registry.block.ModBlocks.PASTEL_GRAY_STONE.get(),net.chaolux.lendersdelight.registry.block.ModBlocks.PASTEL_LIGHT_GRAY_STONE.get(),net.chaolux.lendersdelight.registry.block.ModBlocks.PASTEL_CYAN_STONE.get(),net.chaolux.lendersdelight.registry.block.ModBlocks.PASTEL_PURPLE_STONE.get(),net.chaolux.lendersdelight.registry.block.ModBlocks.PASTEL_BLUE_STONE.get(),net.chaolux.lendersdelight.registry.block.ModBlocks.PASTEL_BROWN_STONE.get(),net.chaolux.lendersdelight.registry.block.ModBlocks.PASTEL_GREEN_STONE.get(),net.chaolux.lendersdelight.registry.block.ModBlocks.PASTEL_RED_STONE.get(),net.chaolux.lendersdelight.registry.block.ModBlocks.PASTEL_BLACK_STONE.get());
    }
}
