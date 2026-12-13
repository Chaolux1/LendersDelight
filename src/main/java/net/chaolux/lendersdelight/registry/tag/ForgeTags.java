package net.chaolux.lendersdelight.registry.tag;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ForgeTags {
    public static final TagKey<Item> AMETHYST_CRAB_MEAT = forgeItemTag("amethyst_crab_meat");
    public static final TagKey<Item> COOKED_AMETHYST_CRAB_MEAT = forgeItemTag("cooked_amethyst_crab_meat");
    public static final TagKey<Item> CORAL_CHUNK = forgeItemTag("coral_chunk");
    public static final TagKey<Item> EGGS = forgeItemTag("eggs");
    public static final TagKey<Item> LION_FISH = forgeItemTag("lionfish");
    public static final TagKey<Item> MALEDICTUS_HEART = forgeItemTag("maledictus_heart");
    public static final TagKey<Item> MEAT = forgeItemTag("meat");
    public static final TagKey<Item> KNIVES = forgeItemTag("tools/knives");

    private static TagKey<Item> forgeItemTag(String path) {
        return ItemTags.create(new ResourceLocation("forge", path));
    }
}
