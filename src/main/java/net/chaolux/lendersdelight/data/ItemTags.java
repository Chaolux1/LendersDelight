package net.chaolux.lendersdelight.data;

import com.github.L_Ender.cataclysm.init.ModBlocks;
import net.chaolux.lendersdelight.registry.item.ModItems;
import net.chaolux.lendersdelight.registry.tag.ForgeTags;
import net.chaolux.lendersdelight.registry.tag.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;

public class ItemTags extends ItemTagsProvider {
    public ItemTags(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> providerCompletableFuture, CompletableFuture<TagsProvider.TagLookup<Block>> tagLookupCompletableFuture, ExistingFileHelper existingFileHelper) {
        super(packOutput,providerCompletableFuture,tagLookupCompletableFuture,"lendersdelight",existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        registerModTags();
        registerForgeTags();
    }

    private void registerModTags() {
        tag(ModTags.Items.EXPLOSION_IMMUNE_ITEM).add(new Item[]{(Item) ModItems.ABYSSAL_KNIFE.get(),(Item) ModItems.IGNITIUM_KNIFE.get()});
        tag(ModTags.Items.KNIVES).add(new Item[]{(Item) ModItems.ABYSSAL_KNIFE.get(),(Item) ModItems.ANCIENT_KNIFE.get(),(Item) ModItems.BLACK_STEEL_KNIFE.get(),(Item) ModItems.CURSIUM_KNIFE.get(),(Item) ModItems.IGNITIUM_KNIFE.get(),(Item) ModItems.LACRIME_ANCHOR_KNIFE.get(),(Item) ModItems.WITHERITE_KNIFE.get()});
        tag(ModTags.Items.ORIGINS_MEAT).add(new Item[]{(Item) ModItems.AMETHYST_CRAB_MEAT_STICK.get(),(Item) ModItems.BERSERKER.get(),(Item) ModItems.COOKED_AMETHYST_CRAB_MEAT.get(),(Item) ModItems.COOKED_BERSERKER.get(),(Item) ModItems.COOKED_KOBOLETON_MEAT.get(),(Item) ModItems.COOKED_CORAL_GOLEM_MEAT.get(),(Item) ModItems.COOKED_ENDER_GOLEM_MEAT.get(),(Item) ModItems.COOKED_LEVIATHAN.get(),(Item) ModItems.COOKED_LIONFISH.get(),(Item) ModItems.COOKED_NETHERITE_MONSTROSITY_MEAT.get(),(Item) ModItems.CORAL_GOLEM_MEAT.get(),(Item) ModItems.AMETHYST_CRAB_MEAT_SLICE.get(),(Item) ModItems.COOKED_AMETHYST_CRAB_MEAT_SLICE.get(),(Item) ModItems.MALEDICTUS_HEART_SLICE.get(),(Item) ModItems.DEEPLING_MEAT.get(),(Item) ModItems.HAM_OF_BERSERKER.get(),(Item) ModItems.IGNIS.get(),(Item) ModItems.IMPROVED_DOG_FOOD.get(),(Item) ModItems.LEVIATHAN.get(),(Item) ModItems.MALEDICTUS_HEART.get(),(Item) ModItems.RAW_DEEPLING_MEAT.get(),(Item) ModItems.WATCHER_HEART.get(),(Item) ModItems.ENDER_GOLEM_MEAT.get(),(Item) ModItems.COOKED_CRAB_LEGS.get(),(Item) ModItems.CRAB_LEGS.get(),(Item) ModItems.HIPPOCAMTUS.get(),(Item) ModItems.SYMBIOCTO_TENTACLE.get(),(Item) ModItems.URCHINKIN.get(),(Item) ModItems.KOBOLETON_MEAT.get(),(Item) ModItems.NETHERITE_MONSTROSITY_MEAT.get(),(Item) ModItems.RAW_BRUTE_DEEPLING_MEAT.get(),(Item) ModItems.RAW_WARLOCK_DEEPLING_MEAT.get(),(Item) ModItems.LIONFISH_SLICE.get()});
        tag(ModTags.Items.KEY).add(new Item[]{(Item) ModItems.MIST_KEY.get(),(Item) ModItems.DRUID_KEY.get(),(Item) ModItems.MANYFACE_KEY.get(),(Item) ModItems.MYCELIUM_KEY.get(),(Item) ModItems.BANQUET_CHICKEN_KEY.get(),(Item) ModItems.STAGE_KEY.get()});
        tag(ModTags.Items.MUSHROOMS).add(new Item[]{(Item) ModItems.MUTAGENIC_MUSHROOM.get(),(Item) ModItems.TEA_MUSHROOM.get(),(Item) Items.RED_MUSHROOM,(Item) Items.BROWN_MUSHROOM,(Item) Items.MUSHROOM_STEM,(Item) vectorwing.farmersdelight.common.registry.ModItems.MUSHROOM_RICE.get()});
    }

    private void registerForgeTags() {
        tag(ForgeTags.AMETHYST_CRAB_MEAT).add(new Item[]{(Item) com.github.L_Ender.cataclysm.init.ModItems.AMETHYST_CRAB_MEAT.get(),(Item) ModItems.AMETHYST_CRAB_MEAT_SLICE.get()});
        tag(ForgeTags.COOKED_AMETHYST_CRAB_MEAT).add(new Item[]{(Item) ModItems.COOKED_AMETHYST_CRAB_MEAT.get(),(Item) ModItems.COOKED_AMETHYST_CRAB_MEAT_SLICE.get()});
        tag(ForgeTags.CORAL_CHUNK).add(new Item[]{(Item) com.github.L_Ender.cataclysm.init.ModItems.CORAL_CHUNK.get(),(Item) ModItems.CORAL_CHUNK_RED_SLICE.get()});
        tag(ForgeTags.EGGS).add(ModBlocks.ABYSSAL_EGG.get().asItem());
        tag(ForgeTags.LION_FISH).add(new Item[]{(Item) com.github.L_Ender.cataclysm.init.ModItems.LIONFISH.get(),(Item) ModItems.LIONFISH_SLICE.get()});
        tag(ForgeTags.MALEDICTUS_HEART).add(new Item[]{(Item) ModItems.MALEDICTUS_HEART.get(),(Item) ModItems.MALEDICTUS_HEART_SLICE.get()});
        tag(ForgeTags.KNIVES).add(new Item[]{(Item) ModItems.ABYSSAL_KNIFE.get(),(Item) ModItems.ANCIENT_KNIFE.get(),(Item) ModItems.BLACK_STEEL_KNIFE.get(),(Item) ModItems.CURSIUM_KNIFE.get(),(Item) ModItems.IGNITIUM_KNIFE.get(),(Item) ModItems.LACRIME_ANCHOR_KNIFE.get(),(Item) ModItems.WITHERITE_KNIFE.get()});
        tag(ForgeTags.MEAT).add(new Item[]{(Item) ModItems.AMETHYST_CRAB_MEAT_STICK.get(),(Item) ModItems.BERSERKER.get(),(Item) ModItems.COOKED_AMETHYST_CRAB_MEAT.get(),(Item) ModItems.COOKED_BERSERKER.get(),(Item) ModItems.COOKED_KOBOLETON_MEAT.get(),(Item) ModItems.COOKED_CORAL_GOLEM_MEAT.get(),(Item) ModItems.COOKED_ENDER_GOLEM_MEAT.get(),(Item) ModItems.COOKED_LEVIATHAN.get(),(Item) ModItems.COOKED_LIONFISH.get(),(Item) ModItems.COOKED_NETHERITE_MONSTROSITY_MEAT.get(),(Item) ModItems.CORAL_GOLEM_MEAT.get(),(Item) ModItems.AMETHYST_CRAB_MEAT_SLICE.get(),(Item) ModItems.COOKED_AMETHYST_CRAB_MEAT_SLICE.get(),(Item) ModItems.MALEDICTUS_HEART_SLICE.get(),(Item) ModItems.DEEPLING_MEAT.get(),(Item) ModItems.HAM_OF_BERSERKER.get(),(Item) ModItems.IGNIS.get(),(Item) ModItems.IMPROVED_DOG_FOOD.get(),(Item) ModItems.LEVIATHAN.get(),(Item) ModItems.MALEDICTUS_HEART.get(),(Item) ModItems.RAW_DEEPLING_MEAT.get(),(Item) ModItems.WATCHER_HEART.get(),(Item) ModItems.ENDER_GOLEM_MEAT.get(),(Item) ModItems.COOKED_CRAB_LEGS.get(),(Item) ModItems.CRAB_LEGS.get(),(Item) ModItems.HIPPOCAMTUS.get(),(Item) ModItems.SYMBIOCTO_TENTACLE.get(),(Item) ModItems.URCHINKIN.get(),(Item) ModItems.KOBOLETON_MEAT.get(),(Item) ModItems.NETHERITE_MONSTROSITY_MEAT.get(),(Item) ModItems.RAW_BRUTE_DEEPLING_MEAT.get(),(Item) ModItems.RAW_WARLOCK_DEEPLING_MEAT.get(),(Item) ModItems.LIONFISH_SLICE.get()});
    }
}
