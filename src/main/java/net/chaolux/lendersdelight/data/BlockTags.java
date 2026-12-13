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
    }
}
