package net.chaolux.lendersdelight.registry.tag;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModTags {

    public static class Items {
        public static final TagKey<Item> EXPLOSION_IMMUNE_ITEM=modItemTag("cataclysm","explosion_immune_item");
        public static final TagKey<Item> KNIVES=modItemTag("farmersdelight","tools/knives");
        public static final TagKey<Item> ORIGINS_MEAT=modItemTag("origins","meat");
        public static final TagKey<Item> KEY=modItemTag("lendersdelight","key");
        public static final TagKey<Item> MUSHROOMS=modItemTag("lendersdelight","fungal");

    }

    public static class Blocks {
        public static final TagKey<Block> HEAT_SOURCES=modBlockTag("farmersdelight","heat_sources");
        public static final TagKey<Block> TRAY_HEAT_SOURCES=modBlockTag("farmersdelight","tray_heat_sources");
    }

    private static TagKey<Item> modItemTag(String path,String string) {
        return ItemTags.create(new ResourceLocation(path, string));
    }

    private static TagKey<Block> modBlockTag(String path,String string) {
        return BlockTags.create(new ResourceLocation(path, string));
    }
}
