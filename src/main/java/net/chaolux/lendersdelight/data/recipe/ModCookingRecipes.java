package net.chaolux.lendersdelight.data.recipe;

import net.chaolux.lendersdelight.registry.item.ModItems;
import net.chaolux.lendersdelight.registry.tag.ForgeTags;
import net.chaolux.lendersdelight.registry.tag.ModTags;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import vectorwing.farmersdelight.client.recipebook.CookingPotRecipeBookTab;
import vectorwing.farmersdelight.common.tag.CommonTags;
import vectorwing.farmersdelight.data.builder.CookingPotRecipeBuilder;

import java.util.function.Consumer;

public class ModCookingRecipes {
    public static void register(Consumer<FinishedRecipe> finishedRecipeConsumer) {
        cookMiscellaneous(finishedRecipeConsumer);
        cookMeals(finishedRecipeConsumer);
    }

    public static void cookMiscellaneous(Consumer<FinishedRecipe> finishedRecipeConsumer) {
        CookingPotRecipeBuilder.cookingPotRecipe((ItemLike) ModItems.ENDER_BLOOD.get(), 1, 200, 1.0F).addIngredient(ModItems.ENDER_GOLEM_MEAT.get()).unlockedByAnyIngredient(ModItems.ENDER_GOLEM_MEAT.get()).setRecipeBookTab(CookingPotRecipeBookTab.DRINKS).save(finishedRecipeConsumer);
        CookingPotRecipeBuilder.cookingPotRecipe((ItemLike) ModItems.VOID_CUSTARD.get(), 1, 200, 1.0F).addIngredient(com.github.L_Ender.cataclysm.init.ModItems.VOID_JAW.get(),2).addIngredient(Items.SUGAR).unlockedByAnyIngredient(com.github.L_Ender.cataclysm.init.ModItems.VOID_JAW.get()).setRecipeBookTab(CookingPotRecipeBookTab.DRINKS).save(finishedRecipeConsumer);
        CookingPotRecipeBuilder.cookingPotRecipe((ItemLike) ModItems.VOID_POPSICLE.get(), 1, 200, 1.0F).addIngredient(com.github.L_Ender.cataclysm.init.ModItems.VOID_JAW.get(),2).addIngredient(Items.SUGAR).addIngredient(Items.ICE).unlockedByAnyIngredient(com.github.L_Ender.cataclysm.init.ModItems.VOID_JAW.get()).setRecipeBookTab(CookingPotRecipeBookTab.DRINKS).save(finishedRecipeConsumer);

    }

    public static void cookMeals(Consumer<FinishedRecipe> finishedRecipeConsumer) {
        CookingPotRecipeBuilder.cookingPotRecipe((ItemLike)ModItems.AMETHYST_CRAB_MEAT_STICK.get(), 1, 200, 1.0F).addIngredient(ModItems.COOKED_AMETHYST_CRAB_MEAT_SLICE.get(),2).unlockedByAnyIngredient(ModItems.COOKED_AMETHYST_CRAB_MEAT_SLICE.get()).setRecipeBookTab(CookingPotRecipeBookTab.MEALS).save(finishedRecipeConsumer);
        CookingPotRecipeBuilder.cookingPotRecipe((ItemLike)ModItems.BERSERKER_STICK.get(), 1, 200, 1.0F).addIngredient(ModItems.COOKED_BERSERKER.get(),2).unlockedByAnyIngredient(ModItems.COOKED_BERSERKER.get()).setRecipeBookTab(CookingPotRecipeBookTab.MEALS).save(finishedRecipeConsumer);
        CookingPotRecipeBuilder.cookingPotRecipe((ItemLike)ModItems.CORAL_AND_VOID.get(), 1, 200, 1.0F).addIngredient(com.github.L_Ender.cataclysm.init.ModItems.CORAL_CHUNK.get()).addIngredient(vectorwing.farmersdelight.common.registry.ModItems.RICE.get()).addIngredient(ModItems.VOID_CUSTARD.get()).unlockedByAnyIngredient(ModItems.VOID_CUSTARD.get()).setRecipeBookTab(CookingPotRecipeBookTab.MEALS).save(finishedRecipeConsumer);
        CookingPotRecipeBuilder.cookingPotRecipe((ItemLike)ModItems.ENDER_BLOOD_GLAZED_MALEDICTUS_HEART.get(), 1, 200, 1.0F).addIngredient(ModItems.MALEDICTUS_HEART.get()).addIngredient(ModItems.ENDER_BLOOD.get()).addIngredient(Items.SWEET_BERRIES,3).unlockedByAnyIngredient(ModItems.MALEDICTUS_HEART.get()).setRecipeBookTab(CookingPotRecipeBookTab.MEALS).save(finishedRecipeConsumer);
        CookingPotRecipeBuilder.cookingPotRecipe((ItemLike)ModItems.GLAZED_REMNANT_SKULL.get(), 1, 200, 1.0F).addIngredient(com.github.L_Ender.cataclysm.init.ModItems.REMNANT_SKULL.get()).addIngredient(Items.SWEET_BERRIES,3).unlockedByAnyIngredient(com.github.L_Ender.cataclysm.init.ModItems.REMNANT_SKULL.get()).setRecipeBookTab(CookingPotRecipeBookTab.MEALS).save(finishedRecipeConsumer);
        CookingPotRecipeBuilder.cookingPotRecipe((ItemLike)ModItems.GRILLED_LIONFISH.get(), 1, 200, 1.0F).addIngredient(ForgeTags.LION_FISH).addIngredient(Items.SWEET_BERRIES,2).addIngredient(vectorwing.farmersdelight.common.registry.ModItems.CABBAGE.get()).unlockedByAnyIngredient(com.github.L_Ender.cataclysm.init.ModItems.LIONFISH.get()).setRecipeBookTab(CookingPotRecipeBookTab.MEALS).save(finishedRecipeConsumer);
        CookingPotRecipeBuilder.cookingPotRecipe((ItemLike)ModItems.HAM_OF_BERSERKER.get(), 1, 200, 1.0F).addIngredient(ModItems.COOKED_BERSERKER.get(),2).addIngredient(Items.COAL).unlockedByAnyIngredient(ModItems.COOKED_BERSERKER.get()).setRecipeBookTab(CookingPotRecipeBookTab.MEALS).save(finishedRecipeConsumer);
        CookingPotRecipeBuilder.cookingPotRecipe((ItemLike)ModItems.IMPROVED_DOG_FOOD.get(), 1, 200, 1.0F).addIngredient(ModItems.COOKED_KOBOLETON_MEAT.get()).addIngredient(com.github.L_Ender.cataclysm.init.ModItems.KOBOLETON_BONE.get()).unlockedByAnyIngredient(com.github.L_Ender.cataclysm.init.ModItems.KOBOLETON_BONE.get()).setRecipeBookTab(CookingPotRecipeBookTab.MEALS).save(finishedRecipeConsumer);
        CookingPotRecipeBuilder.cookingPotRecipe((ItemLike)ModItems.KOBOLETON_PUMPKIN.get(), 1, 200, 1.0F,Items.PUMPKIN).addIngredient(ModItems.COOKED_KOBOLETON_MEAT.get(),2).unlockedByAnyIngredient(ModItems.COOKED_KOBOLETON_MEAT.get()).setRecipeBookTab(CookingPotRecipeBookTab.MEALS).save(finishedRecipeConsumer);
        CookingPotRecipeBuilder.cookingPotRecipe((ItemLike)ModItems.LEVIATHAN_AND_ABYSSAL_EGG.get(), 1, 200, 1.0F).addIngredient(ModItems.COOKED_LEVIATHAN.get()).addIngredient(ModItems.FRIED_ABYSSAL_EGG.get(),2).unlockedByAnyIngredient(ModItems.COOKED_LEVIATHAN.get()).setRecipeBookTab(CookingPotRecipeBookTab.MEALS).save(finishedRecipeConsumer);
        CookingPotRecipeBuilder.cookingPotRecipe((ItemLike)ModItems.MALEDICTUS_HEART_STEW.get(), 1, 200, 1.0F).addIngredient(ModItems.MALEDICTUS_HEART.get()).addIngredient(vectorwing.farmersdelight.common.registry.ModItems.TOMATO_SAUCE.get()).unlockedByAnyIngredient(ModItems.MALEDICTUS_HEART.get()).setRecipeBookTab(CookingPotRecipeBookTab.MEALS).save(finishedRecipeConsumer);
        CookingPotRecipeBuilder.cookingPotRecipe((ItemLike)ModItems.PASTA_WITH_WITHERITE.get(), 1, 200, 1.0F).addIngredient(com.github.L_Ender.cataclysm.init.ModItems.WITHERITE_INGOT.get()).addIngredient(Items.CYAN_DYE).addIngredient(CommonTags.Items.PASTA_RAW_PASTA).addIngredient(vectorwing.farmersdelight.common.registry.ModItems.TOMATO_SAUCE.get()).unlockedByAnyIngredient(com.github.L_Ender.cataclysm.init.ModItems.WITHERITE_INGOT.get()).setRecipeBookTab(CookingPotRecipeBookTab.MEALS).save(finishedRecipeConsumer);
        CookingPotRecipeBuilder.cookingPotRecipe((ItemLike)ModItems.RED_CORAL_STEW.get(), 1, 200, 1.0F).addIngredient(com.github.L_Ender.cataclysm.init.ModItems.CORAL_CHUNK.get()).addIngredient(vectorwing.farmersdelight.common.registry.ModItems.TOMATO_SAUCE.get()).unlockedByAnyIngredient(com.github.L_Ender.cataclysm.init.ModItems.CORAL_CHUNK.get()).setRecipeBookTab(CookingPotRecipeBookTab.MEALS).save(finishedRecipeConsumer);
        CookingPotRecipeBuilder.cookingPotRecipe((ItemLike)ModItems.SCYLLA_SNAKE_GLAZED_CINDARIA_HAT.get(), 1, 200, 1.0F).addIngredient(ModItems.CINDARIA_HAT.get()).addIngredient(ModItems.SCYLLA_SNAKE.get()).unlockedByAnyIngredient(ModItems.SCYLLA_SNAKE.get()).setRecipeBookTab(CookingPotRecipeBookTab.MEALS).save(finishedRecipeConsumer);
        CookingPotRecipeBuilder.cookingPotRecipe((ItemLike)ModItems.SEA_MEAT_SALAD.get(), 1, 200, 1.0F).addIngredient(ModItems.COOKED_CRAB_LEGS.get()).addIngredient(ModItems.HIPPOCAMTUS.get()).addIngredient(ModItems.SYMBIOCTO_TENTACLE.get()).unlockedByAnyIngredient(ModItems.SYMBIOCTO_TENTACLE.get()).setRecipeBookTab(CookingPotRecipeBookTab.MEALS).save(finishedRecipeConsumer);
        CookingPotRecipeBuilder.cookingPotRecipe((ItemLike)ModItems.URCHINKIN_PUMPKIN.get(), 1, 200, 1.0F,Items.PUMPKIN).addIngredient(ModItems.URCHINKIN.get()).unlockedByAnyIngredient(ModItems.URCHINKIN.get()).setRecipeBookTab(CookingPotRecipeBookTab.MEALS).save(finishedRecipeConsumer);
        CookingPotRecipeBuilder.cookingPotRecipe((ItemLike)ModItems.CRYSTALLIZED_CORAL_POTATO.get(), 1, 200, 1.0F,Items.POTATO).addIngredient(com.github.L_Ender.cataclysm.init.ModItems.CRYSTALLIZED_CORAL_FRAGMENTS.get()).addIngredient(vectorwing.farmersdelight.common.registry.ModItems.RICE.get()).unlockedByAnyIngredient(com.github.L_Ender.cataclysm.init.ModItems.CRYSTALLIZED_CORAL_FRAGMENTS.get()).setRecipeBookTab(CookingPotRecipeBookTab.MEALS).save(finishedRecipeConsumer);
    }
}
