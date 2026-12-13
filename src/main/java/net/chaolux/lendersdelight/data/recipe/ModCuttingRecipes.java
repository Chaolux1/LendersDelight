package net.chaolux.lendersdelight.data.recipe;

import net.chaolux.lendersdelight.registry.item.ModItems;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import vectorwing.farmersdelight.data.builder.CuttingBoardRecipeBuilder;

import java.util.function.Consumer;

import static vectorwing.farmersdelight.data.recipe.CuttingRecipes.KNIVES;

public class ModCuttingRecipes {
    public static void register(Consumer<FinishedRecipe> finishedRecipeConsumer) {
        cuttingFoods(finishedRecipeConsumer);
    }

    public static void cuttingFoods(Consumer<FinishedRecipe> finishedRecipeConsumer) {
        foodCuttingRecipes(CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of((ItemLike) com.github.L_Ender.cataclysm.init.ModItems.AMETHYST_CRAB_MEAT.get()), KNIVES, (ItemLike) ModItems.AMETHYST_CRAB_MEAT_SLICE.get(), 2),finishedRecipeConsumer);
        foodCuttingRecipes(CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of((ItemLike) com.github.L_Ender.cataclysm.init.ModItems.CORAL_CHUNK.get()), KNIVES, (ItemLike) ModItems.CORAL_CHUNK_RED_SLICE.get(), 2),finishedRecipeConsumer);
        foodCuttingRecipes(CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of((ItemLike) com.github.L_Ender.cataclysm.init.ModItems.LIONFISH.get()), KNIVES, (ItemLike) ModItems.LIONFISH_SLICE.get(), 2),finishedRecipeConsumer);
        foodCuttingRecipes(CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of((ItemLike) ModItems.COOKED_AMETHYST_CRAB_MEAT.get()), KNIVES, (ItemLike) ModItems.COOKED_AMETHYST_CRAB_MEAT_SLICE.get(), 2),finishedRecipeConsumer);
        foodCuttingRecipes(CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of((ItemLike) ModItems.MALEDICTUS_HEART.get()), KNIVES, (ItemLike) ModItems.MALEDICTUS_HEART_SLICE.get(), 2),finishedRecipeConsumer);
        foodCuttingRecipes(CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of((ItemLike) ModItems.CRYSTALLIZED_CORAL_PIE.get()), KNIVES, (ItemLike) ModItems.CRYSTALLIZED_CORAL_PIE_SLICE.get(), 4),finishedRecipeConsumer);
    }

    private static void foodCuttingRecipes(CuttingBoardRecipeBuilder cuttingBoardRecipeBuilder,Consumer<FinishedRecipe> finishedRecipeConsumer) {
        cuttingBoardRecipeBuilder.save(finishedRecipeConsumer,new ResourceLocation("lendersdelight","slice/" + CuttingBoardRecipeBuilder.getDefaultRecipeId(cuttingBoardRecipeBuilder.getResult()).getPath()));
    }
}
