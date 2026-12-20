package net.chaolux.lendersdelight.registry.item;

import com.tterrag.registrate.Registrate;
import com.tterrag.registrate.builders.ItemBuilder;
import com.tterrag.registrate.providers.ProviderType;
import com.tterrag.registrate.util.entry.ItemEntry;
import com.tterrag.registrate.util.nullness.NonNullFunction;
import net.chaolux.lendersdelight.LendersDelight;
import net.chaolux.lendersdelight.coomon.item.*;
import net.chaolux.lendersdelight.coomon.stat.StatConsumableItem;
import net.chaolux.lendersdelight.registry.block.ModBlocks;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.Block;
import vectorwing.farmersdelight.common.item.ConsumableItem;
import vectorwing.farmersdelight.common.item.KnifeItem;

public class ModItems {
    public static final Registrate REGISTRATE;

    public static final ItemEntry<StatConsumableItem> AMETHYST_CRAB_MEAT_STICK;
    public static final ItemEntry<StatConsumableItem> AMETHYST_CRAB_SANDWICH;
    public static final ItemEntry<StatConsumableItem> BERSERKER;
    public static final ItemEntry<StatConsumableItem> BERSERKER_STICK;
    public static final ItemEntry<StatConsumableItem> KOBOLETON_MEAT;
    public static final ItemEntry<CookedAmethystCrabMeatItem> COOKED_AMETHYST_CRAB_MEAT;
    public static final ItemEntry<StatConsumableItem> COOKED_BERSERKER;
    public static final ItemEntry<StatConsumableItem> COOKED_KOBOLETON_MEAT;
    public static final ItemEntry<StatConsumableItem> COOKED_CORAL_GOLEM_MEAT;
    public static final ItemEntry<StatConsumableItem> COOKED_ENDER_GOLEM_MEAT;
    public static final ItemEntry<StatConsumableItem> COOKED_LEVIATHAN;
    public static final ItemEntry<ConsumableItem> COOKED_LIONFISH;
    public static final ItemEntry<StatConsumableItem> COOKED_NETHERITE_MONSTROSITY_MEAT;
    public static final ItemEntry<StatConsumableItem> CORAL_AND_VOID;
    public static final ItemEntry<StatConsumableItem> CORAL_CHUNK_SANDWICH;
    public static final ItemEntry<StatConsumableItem> CORAL_GOLEM_MEAT;
    public static final ItemEntry<StatConsumableItem> CRYSTALLIZED_CORAL_POTATO;
    public static final ItemEntry<StatConsumableItem> CRYSTALLIZED_CORAL_ROLL;
    public static final ItemEntry<ConsumableItem> AMETHYST_CRAB_MEAT_SLICE;
    public static final ItemEntry<ConsumableItem> COOKED_AMETHYST_CRAB_MEAT_SLICE;
    public static final ItemEntry<ConsumableItem> CORAL_CHUNK_RED_SLICE;
    public static final ItemEntry<StatConsumableItem> MALEDICTUS_HEART_SLICE;
    public static final ItemEntry<StatConsumableItem> DEEPLING_MEAT;
    public static final ItemEntry<StatConsumableItem> ENDER_BLOOD;
    public static final ItemEntry<StatConsumableItem> ENDER_BLOOD_GLAZED_MALEDICTUS_HEART;
    public static final ItemEntry<StatConsumableItem> FRIED_ABYSSAL_EGG;
    public static final ItemEntry<StatConsumableItem> GLAZED_REMNANT_SKULL;
    public static final ItemEntry<StatConsumableItem> GRILLED_LIONFISH;
    public static final ItemEntry<StatConsumableItem> HAM_OF_BERSERKER;
    public static final ItemEntry<StatConsumableItem> IGNIS;
    public static final ItemEntry<ImprovedDogFoodItem> IMPROVED_DOG_FOOD;
    public static final ItemEntry<KoboletonPumpkinItem> KOBOLETON_PUMPKIN;
    public static final ItemEntry<StatConsumableItem> LEVIATHAN;
    public static final ItemEntry<StatConsumableItem> LEVIATHAN_AND_ABYSSAL_EGG;
    public static final ItemEntry<Item> LIONFISH_ROLL;
    public static final ItemEntry<Item> LIONFISH_SLICE;
    public static final ItemEntry<StatConsumableItem> MALEDICTUS_HEART;
    public static final ItemEntry<StatConsumableItem> MALEDICTUS_HEART_STEW;
    public static final ItemEntry<StatConsumableItem> NETHERITE_MONSTROSITY_MEAT;
    public static final ItemEntry<StatConsumableItem> PASTA_WITH_WITHERITE;
    public static final ItemEntry<StatConsumableItem> RAW_DEEPLING_MEAT;
    public static final ItemEntry<StatConsumableItem> RED_CORAL_STEW;
    public static final ItemEntry<StatConsumableItem> VOID_CUSTARD;
    public static final ItemEntry<VoidPopsicle> VOID_POPSICLE;
    public static final ItemEntry<StatConsumableItem> WATCHER_HEART;
    public static final ItemEntry<StatConsumableItem> ENDER_GOLEM_MEAT;
    public static final ItemEntry<AbyssalKnife> ABYSSAL_KNIFE;
    public static final ItemEntry<KnifeItem> ANCIENT_KNIFE;
    public static final ItemEntry<KnifeItem> BLACK_STEEL_KNIFE;
    public static final ItemEntry<KnifeItem> IGNITIUM_KNIFE;
    public static final ItemEntry<KnifeItem> WITHERITE_KNIFE;
    public static final ItemEntry<StatConsumableItem> HONEY_GLAZED_HORN;
    public static final ItemEntry<KnifeItem> CURSIUM_KNIFE;
    public static final ItemEntry<StatConsumableItem> ENDER_GUARDIAN_CRYSTAL;
    public static final ItemEntry<BlockItem> CRYSTALLIZED_CORAL_PIE;
    public static final ItemEntry<StatConsumableItem> CRYSTALLIZED_CORAL_PIE_SLICE;
    public static final ItemEntry<CindariaHatItem> CINDARIA_HAT;
    public static final ItemEntry<StatConsumableItem> COOKED_CRAB_LEGS;
    public static final ItemEntry<StatConsumableItem> CRAB_LEGS;
    public static final ItemEntry<StatConsumableItem> HIPPOCAMTUS;
    public static final ItemEntry<StatConsumableItem> SCYLLA_SNAKE;
    public static final ItemEntry<StatConsumableItem> SCYLLA_SNAKE_GLAZED_CINDARIA_HAT;
    public static final ItemEntry<StatConsumableItem> SEA_MEAT_SALAD;
    public static final ItemEntry<SymbioctoTentacleItem> SYMBIOCTO_TENTACLE;
    public static final ItemEntry<ConsumableItem> URCHINKIN;
    public static final ItemEntry<UrchinkinPumpkinItem> URCHINKIN_PUMPKIN;
    public static final ItemEntry<KnifeItem> LACRIME_ANCHOR_KNIFE;
    public static final ItemEntry<StatConsumableItem> RAW_BRUTE_DEEPLING_MEAT;
    public static final ItemEntry<StatConsumableItem> RAW_WARLOCK_DEEPLING_MEAT;
    public static final ItemEntry<Item> MIST_KEY;
    public static final ItemEntry<Item> MIST_FRAGMENT;
    public static final ItemEntry<Item> DRUID_KEY;
    public static final ItemEntry<Item> DRUID_STAFF;
    public static final ItemEntry<Item> MANDRAKE_LEAF;
    public static final ItemEntry<Item> MANYFACE_KEY;
    public static final ItemEntry<Item> MYCELIUM_KEY;
    public static final ItemEntry<Item> MUTAGENIC_MUSHROOM;
    public static final ItemEntry<Item> TEA_MUSHROOM;
    public static final ItemEntry<Item> BANQUET_CHICKEN_KEY;
    public static final ItemEntry<Item> CHICKEN_PIECE;
    public static final ItemEntry<Item> STAGE_KEY;
    public static final ItemEntry<Item> SPIRIT_STICK;
    public static final ItemEntry<Item> SPIRIT_INGOT;
    public static final ItemEntry<Item> MIRROR_FRAGMENT;
    public static final ItemEntry<Item> MIRROR_INGOT;
    public static final ItemEntry<Item> TIME_SHARD;
    public static final ItemEntry<ArmorItem> CLOWN_MASK;

    public static ItemBuilder<StatConsumableItem,Registrate> registerWithTab(String name, FoodProperties foodProperties,boolean value) {
        return registerWithTab(name,foodProperties,properties -> new StatConsumableItem(properties,value));
    }

    public static <T extends Item> ItemBuilder<T,Registrate> registerWithTab(String name, FoodProperties foodProperties,NonNullFunction<Item.Properties,T> propertiesTNonNullFunction) {
        return REGISTRATE.item(name,propertiesTNonNullFunction).properties(properties -> properties.food(foodProperties));
    }

    public static ItemEntry<StatConsumableItem> bowlFoodItem(String name, FoodProperties foodProperties,boolean value) {
        return registerWithTab(name,foodProperties,value).properties(properties -> properties.craftRemainder(Items.BOWL).stacksTo(16)).register();
    }

    public static ItemEntry<StatConsumableItem> bowlFoodItem(String name, FoodProperties foodProperties,boolean value,String string) {
        return registerWithTab(name,foodProperties,value).properties(properties -> properties.craftRemainder(Items.BOWL).stacksTo(16)).lang(string).register();
    }

    public static <T extends Item> ItemEntry<T> bowlFoodItem(String name, FoodProperties foodProperties,NonNullFunction<Item.Properties,T> propertiesTNonNullFunction) {
        return registerWithTab(name,foodProperties,propertiesTNonNullFunction).properties(properties -> properties.craftRemainder(Items.BOWL).stacksTo(16)).register();
    }

    public static ItemEntry<StatConsumableItem> drinkItem(String name, FoodProperties foodProperties,boolean value) {
        return registerWithTab(name,foodProperties,value).properties(properties -> properties.craftRemainder(Items.GLASS_BOTTLE).stacksTo(16)).register();
    }

    public static ItemEntry<StatConsumableItem> stickItem(String name, FoodProperties foodProperties,boolean value) {
        return registerWithTab(name,foodProperties,value).properties(properties -> properties.craftRemainder(Items.STICK)).register();
    }

    public static <T extends Item> ItemEntry<T> stickItem(String name, FoodProperties foodProperties,NonNullFunction<Item.Properties,T> propertiesNonNullFunction) {
        return registerWithTab(name,foodProperties,propertiesNonNullFunction).properties(properties -> properties.craftRemainder(Items.STICK)).register();
    }

    public static ItemEntry<ConsumableItem> consumableItem(String name, FoodProperties foodProperties,boolean value) {
        return registerWithTab(name,foodProperties,properties -> new ConsumableItem(properties,value)).register();
    }

    private static <T extends Item> ItemEntry<T> knifeItem(String name, NonNullFunction<Item.Properties,T> propertiesTNonNullFunction) {
        return REGISTRATE.item(name,propertiesTNonNullFunction).model((itemTDataGenContext, registrateItemModelProvider) -> registrateItemModelProvider.handheld(itemTDataGenContext)).register();
    }

    public static ItemEntry<Item> ingredientItem(String name) {
        return REGISTRATE.item(name,Item::new).register();
    }

    public static ItemEntry<Item> keyItem(String name) {
        return REGISTRATE.item(name,Item::new).properties(properties -> properties.stacksTo(1)).register();
    }

    public static void register() {

    }

    static {
        REGISTRATE=LendersDelight.registrate();

        CORAL_AND_VOID = bowlFoodItem("coral_and_void", FoodValues.CORAL_AND_VOID, true,"Coral and Void");
        ENDER_BLOOD_GLAZED_MALEDICTUS_HEART = bowlFoodItem("ender_blood_glazed_maledictus_heart", FoodValues.ENDER_BLOOD_GLAZED_MALEDICTUS_HEART, true);
        GLAZED_REMNANT_SKULL = bowlFoodItem("glazed_remnant_skull", FoodValues.GLAZED_REMNANT_SKULL, true);
        GRILLED_LIONFISH = bowlFoodItem("grilled_lionfish", FoodValues.GRILLED_LIONFISH,false);
        HAM_OF_BERSERKER = bowlFoodItem("ham_of_berserker", FoodValues.HAM_OF_BERSERKER, true,"Ham of Berserker");
        LEVIATHAN_AND_ABYSSAL_EGG = bowlFoodItem("leviathan_and_abyssal_egg", FoodValues.LEVIATHAN_AND_ABYSSAL_EGG, true,"Leviathan and Abyssal Egg");
        MALEDICTUS_HEART_STEW = bowlFoodItem("maledictus_heart_stew", FoodValues.MALEDICTUS_HEART_STEW, true);
        PASTA_WITH_WITHERITE = bowlFoodItem("pasta_with_witherite", FoodValues.PASTA_WITH_WITHERITE, true,"Pasta with Witherite");
        RED_CORAL_STEW = bowlFoodItem("red_coral_stew", FoodValues.RED_CORAL_STEW, true);
        HONEY_GLAZED_HORN = bowlFoodItem("honey_glazed_horn", FoodValues.HONEY_GLAZED_HORN, true);

        ENDER_BLOOD = drinkItem("ender_blood", FoodValues.ENDER_BLOOD, true);
        VOID_CUSTARD = drinkItem("void_custard", FoodValues.VOID_CUSTARD, true);

        AMETHYST_CRAB_MEAT_STICK = stickItem("amethyst_crab_meat_stick", FoodValues.AMETHYST_CRAB_MEAT_STICK, true);
        BERSERKER_STICK = stickItem("berserker_stick", FoodValues.BERSERKER_STICK, true);
        VOID_POPSICLE = stickItem("void_popsicle", FoodValues.VOID_POPSICLE,VoidPopsicle::new);

        AMETHYST_CRAB_SANDWICH = registerWithTab("amethyst_crab_sandwich", FoodValues.AMETHYST_CRAB_SANDWICH,true).register();
        BERSERKER = registerWithTab("berserker", FoodValues.BERSERKER,false).register();
        KOBOLETON_MEAT = registerWithTab("koboleton_meat", FoodValues.KOBOLETON_MEAT,false).register();
        COOKED_AMETHYST_CRAB_MEAT = registerWithTab("cooked_amethyst_crab_meat", FoodValues.COOKED_AMETHYST_CRAB_MEAT,CookedAmethystCrabMeatItem::new).register();
        COOKED_BERSERKER = registerWithTab("cooked_berserker", FoodValues.COOKED_BERSERKER,false).register();
        COOKED_KOBOLETON_MEAT = registerWithTab("cooked_koboleton_meat", FoodValues.COOKED_KOBOLETON_MEAT,false).register();
        COOKED_CORAL_GOLEM_MEAT = registerWithTab("cooked_coral_golem_meat", FoodValues.COOKED_CORAL_GOLEM_MEAT,false).register();
        COOKED_ENDER_GOLEM_MEAT = registerWithTab("cooked_ender_golem_meat", FoodValues.COOKED_ENDER_GOLEM_MEAT,false).register();
        COOKED_LEVIATHAN = registerWithTab("cooked_leviathan", FoodValues.COOKED_LEVIATHAN, true).register();
        COOKED_LIONFISH = consumableItem("cooked_lionfish", FoodValues.COOKED_LIONFISH,true);
        COOKED_NETHERITE_MONSTROSITY_MEAT = registerWithTab("cooked_netherite_monstrosity_meat", FoodValues.COOKED_NETHERITE_MONSTROSITY_MEAT,false).register();
        CORAL_CHUNK_SANDWICH = registerWithTab("coral_chunk_sandwich", FoodValues.CORAL_CHUNK_SANDWICH,true).register();
        CORAL_GOLEM_MEAT = registerWithTab("coral_golem_meat", FoodValues.CORAL_GOLEM_MEAT,true).register();
        CRYSTALLIZED_CORAL_POTATO = registerWithTab("crystallized_coral_potato", FoodValues.CRYSTALLIZED_CORAL_POTATO, true).register();
        CRYSTALLIZED_CORAL_ROLL = registerWithTab("crystallized_coral_roll", FoodValues.CRYSTALLIZED_CORAL_ROLL,true).register();
        AMETHYST_CRAB_MEAT_SLICE = consumableItem("amethyst_crab_meat_slice", FoodValues.AMETHYST_CRAB_MEAT_SLICE,true);
        COOKED_AMETHYST_CRAB_MEAT_SLICE = consumableItem("cooked_amethyst_crab_meat_slice", FoodValues.COOKED_AMETHYST_CRAB_MEAT_SLICE,true);
        CORAL_CHUNK_RED_SLICE = consumableItem("coral_chunk_red_slice", FoodValues.CORAL_CHUNK_RED_SLICE,true);
        MALEDICTUS_HEART_SLICE = registerWithTab("maledictus_heart_slice", FoodValues.MALEDICTUS_HEART_SLICE,true).register();
        DEEPLING_MEAT = registerWithTab("deepling_meat", FoodValues.DEEPLING_MEAT,true).register();
        FRIED_ABYSSAL_EGG = registerWithTab("fried_abyssal_egg", FoodValues.FRIED_ABYSSAL_EGG,true).register();
        IGNIS = registerWithTab("ignis", FoodValues.IGNIS, true).register();
        KOBOLETON_PUMPKIN = registerWithTab("koboleton_pumpkin", FoodValues.KOBOLETON_PUMPKIN,KoboletonPumpkinItem::new).register();
        LEVIATHAN = registerWithTab("leviathan", FoodValues.LEVIATHAN, true).register();
        LIONFISH_ROLL = registerWithTab("lionfish_roll", FoodValues.LIONFISH_ROLL,Item::new).register();
        LIONFISH_SLICE = registerWithTab("lionfish_slice", FoodValues.LIONFISH_SLICE,Item::new).register();
        MALEDICTUS_HEART = registerWithTab("maledictus_heart", FoodValues.MALEDICTUS_HEART, true).register();
        NETHERITE_MONSTROSITY_MEAT = registerWithTab("netherite_monstrosity_meat", FoodValues.NETHERITE_MONSTROSITY_MEAT,true).register();
        RAW_DEEPLING_MEAT = registerWithTab("raw_deepling_meat", FoodValues.RAW_DEEPLING_MEAT,true).register();
        RAW_BRUTE_DEEPLING_MEAT = registerWithTab("raw_brute_deepling_meat", FoodValues.RAW_DEEPLING_MEAT,true).register();
        RAW_WARLOCK_DEEPLING_MEAT = registerWithTab("raw_warlock_deepling_meat", FoodValues.RAW_DEEPLING_MEAT,true).register();
        WATCHER_HEART = registerWithTab("watcher_heart", FoodValues.WATCHER_HEART, true).register();
        ENDER_GOLEM_MEAT = registerWithTab("ender_golem_meat", FoodValues.ENDER_GOLEM_MEAT,false).register();
        ENDER_GUARDIAN_CRYSTAL = registerWithTab("ender_guardian_crystal", FoodValues.ENDER_GUARDIAN_CRYSTAL, true).register();
        CRYSTALLIZED_CORAL_PIE_SLICE = registerWithTab("crystallized_coral_pie_slice", FoodValues.CRYSTALLIZED_CORAL_PIE_SLICE,true).register();
        CINDARIA_HAT = registerWithTab("cindaria_hat", FoodValues.CINDARIA_HAT,CindariaHatItem::new).register();
        COOKED_CRAB_LEGS = registerWithTab("cooked_crab_legs", FoodValues.COOKED_CRAB_LEGS,false).register();
        CRAB_LEGS = registerWithTab("crab_legs", FoodValues.CRAB_LEGS,false).register();
        HIPPOCAMTUS = registerWithTab("hippocamtus", FoodValues.HIPPOCAMTUS,false).register();
        SCYLLA_SNAKE = registerWithTab("scylla_snake", FoodValues.SCYLLA_SNAKE,true).register();
        SCYLLA_SNAKE_GLAZED_CINDARIA_HAT = bowlFoodItem("scylla_snake_glazed_cindaria_hat", FoodValues.SCYLLA_SNAKE_GLAZED_CINDARIA_HAT,true);
        SEA_MEAT_SALAD = bowlFoodItem("sea_meat_salad", FoodValues.SEA_MEAT_SALAD,false);
        SYMBIOCTO_TENTACLE = registerWithTab("symbiocto_tentacle", FoodValues.SYMBIOCTO_TENTACLE,SymbioctoTentacleItem::new).register();
        URCHINKIN = consumableItem("urchinkin", FoodValues.URCHINKIN,true);
        URCHINKIN_PUMPKIN = registerWithTab("urchinkin_pumpkin", FoodValues.URCHINKIN_PUMPKIN,UrchinkinPumpkinItem::new).register();
        CRYSTALLIZED_CORAL_PIE = REGISTRATE.item("crystallized_coral_pie", properties -> new BlockItem((Block) ModBlocks.CRYSTALLIZED_CORAL_PIE.get(),properties)).setData(ProviderType.LANG,((itemBlockItemDataGenContext, registrateLangProvider) -> {})).register();

        IMPROVED_DOG_FOOD = bowlFoodItem("improved_dog_food", FoodValues.IMPROVED_DOG_FOOD,ImprovedDogFoodItem::new);

        ABYSSAL_KNIFE = knifeItem("abyssal_knife", properties -> new AbyssalKnife(Tiers.NETHERITE, 0.5F, -2.0F, properties.fireResistant()));
        ANCIENT_KNIFE = knifeItem("ancient_knife", properties -> new KnifeItem(Tiers.DIAMOND, 0.5F, -2.0F, properties));
        BLACK_STEEL_KNIFE = knifeItem("black_steel_knife", properties -> new KnifeItem(Tiers.DIAMOND, 0.5F, -2.0F, properties));
        IGNITIUM_KNIFE = knifeItem("ignitium_knife", properties -> new KnifeItem(Tiers.DIAMOND, 0.5F, -2.0F, properties.fireResistant()));
        WITHERITE_KNIFE = knifeItem("witherite_knife", properties -> new KnifeItem(Tiers.DIAMOND, 0.5F, -2.0F, properties.fireResistant()));
        CURSIUM_KNIFE = knifeItem("cursium_knife", properties -> new KnifeItem(Tiers.NETHERITE, 0.5F, -2.0F, properties.fireResistant()));
        LACRIME_ANCHOR_KNIFE = knifeItem("lacrime_anchor_knife", properties -> new KnifeItem(Tiers.NETHERITE, 0.5F, -2.0F, properties));

        MIST_KEY=keyItem("mist_key");
        MIST_FRAGMENT=ingredientItem("mist_fragment");
        DRUID_KEY=keyItem("druid_key");
        DRUID_STAFF=REGISTRATE.item("druid_staff",Item::new).properties(properties -> properties.durability(256)).register();
        MANDRAKE_LEAF=ingredientItem("mandrake_leaf");
        MANYFACE_KEY=keyItem("manyface_key");
        MYCELIUM_KEY =keyItem("mycelium_key");
        MUTAGENIC_MUSHROOM=registerWithTab("mutagenic_mushroom",FoodValues.MUTAGENIC_MUSHROOM,Item::new).register();
        TEA_MUSHROOM=registerWithTab("tea_mushroom",FoodValues.TEA_MUSHROOM,Item::new).register();
        BANQUET_CHICKEN_KEY=keyItem("banquet_chicken_key");
        CHICKEN_PIECE=registerWithTab("chicken_piece",FoodValues.CHICKEN_PIECE,Item::new).register();
        STAGE_KEY=keyItem("stage_key");
        SPIRIT_STICK=ingredientItem("spirit_stick");
        SPIRIT_INGOT=ingredientItem("spirit_ingot");
        MIRROR_FRAGMENT=ingredientItem("mirror_fragment");
        MIRROR_INGOT=ingredientItem("mirror_ingot");
        TIME_SHARD=ingredientItem("time_shard");
        CLOWN_MASK=REGISTRATE.item("clown_mask",properties -> new ArmorItem(ArmorMaterials.LEATHER,ArmorItem.Type.HELMET,properties)).register();
    }
}
