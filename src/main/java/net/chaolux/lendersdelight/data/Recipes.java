package net.chaolux.lendersdelight.data;

import net.chaolux.lendersdelight.data.recipe.ModCookingRecipes;
import net.chaolux.lendersdelight.data.recipe.ModCraftingRecipes;
import net.chaolux.lendersdelight.data.recipe.ModCuttingRecipes;
import net.chaolux.lendersdelight.data.recipe.ModSmeltingRecipes;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeProvider;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.function.Consumer;

@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
public class Recipes extends RecipeProvider {
    public Recipes(PackOutput packOutput) {
        super(packOutput);
    }

    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> finishedRecipeConsumer) {
        ModCraftingRecipes.register(finishedRecipeConsumer);
        ModCookingRecipes.register(finishedRecipeConsumer);
        ModCuttingRecipes.register(finishedRecipeConsumer);
        ModSmeltingRecipes.register(finishedRecipeConsumer);
    }

}
