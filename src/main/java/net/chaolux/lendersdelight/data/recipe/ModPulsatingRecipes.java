package net.chaolux.lendersdelight.data.recipe;

import net.chaolux.lendersdelight.data.builder.PulsatingRecipeBuilder;
import net.chaolux.lendersdelight.registry.block.ModBlocks;
import net.chaolux.lendersdelight.registry.item.ModItems;
import net.minecraft.data.recipes.FinishedRecipe;

import java.util.function.Consumer;

public class ModPulsatingRecipes {
    public static void register(Consumer<FinishedRecipe> finishedRecipeConsumer) {
        pulsatingItem(finishedRecipeConsumer);
        pulsatingRepair(finishedRecipeConsumer);
    }

    public static void pulsatingItem(Consumer<FinishedRecipe> finishedRecipeConsumer) {
        PulsatingRecipeBuilder.pulsatingRecipeBuilder(ModItems.MIST_KEY.get()).recipeBuilder(ModItems.MIST_FRAGMENT.get(),8).save(finishedRecipeConsumer);
    }

    public static void pulsatingRepair(Consumer<FinishedRecipe> finishedRecipeConsumer) {
        PulsatingRecipeBuilder.pulsatingRecipeBuilder(ModItems.DRUID_STAFF.get()).recipeBuilder(ModItems.DRUID_STAFF.get()).recipeBuilder(ModBlocks.ETERNAL_LEAVES.get()).repair(256).save(finishedRecipeConsumer);
    }
}
