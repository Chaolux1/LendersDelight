package net.chaolux.lendersdelight.data.recipe;

import com.github.L_Ender.cataclysm.init.ModBlocks;
import net.chaolux.lendersdelight.registry.item.ModItems;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

import java.util.function.Consumer;

public class ModSmeltingRecipes {
    public static void register(Consumer<FinishedRecipe> finishedRecipeConsumer) {
        foodSmeltingRecipes("cooked_amethyst_crab_meat", com.github.L_Ender.cataclysm.init.ModItems.AMETHYST_CRAB_MEAT.get(), (ItemLike) ModItems.COOKED_AMETHYST_CRAB_MEAT.get(), 0.35F, finishedRecipeConsumer);
        foodSmeltingRecipes("cooked_amethyst_crab_meat_slice", ModItems.AMETHYST_CRAB_MEAT_SLICE.get(), (ItemLike) ModItems.COOKED_AMETHYST_CRAB_MEAT_SLICE.get(), 0.35F, finishedRecipeConsumer);
        foodSmeltingRecipes("cooked_berserker", ModItems.BERSERKER.get(), (ItemLike) ModItems.COOKED_BERSERKER.get(), 0.35F, finishedRecipeConsumer);
        foodSmeltingRecipes("cooked_coral_golem_meat", ModItems.CORAL_GOLEM_MEAT.get(), (ItemLike) ModItems.COOKED_CORAL_GOLEM_MEAT.get(), 0.35F, finishedRecipeConsumer);
        foodSmeltingRecipes("cooked_crab_legs", ModItems.CRAB_LEGS.get(), (ItemLike) ModItems.COOKED_CRAB_LEGS.get(), 0.35F, finishedRecipeConsumer);
        foodSmeltingRecipes("cooked_ender_golem_meat", ModItems.ENDER_GOLEM_MEAT.get(), (ItemLike) ModItems.COOKED_ENDER_GOLEM_MEAT.get(), 0.35F, finishedRecipeConsumer);
        foodSmeltingRecipes("cooked_koboleton_meat", ModItems.KOBOLETON_MEAT.get(), (ItemLike) ModItems.COOKED_KOBOLETON_MEAT.get(), 0.35F, finishedRecipeConsumer);
        foodSmeltingRecipes("cooked_leviathan", ModItems.LEVIATHAN.get(), (ItemLike) ModItems.COOKED_LEVIATHAN.get(), 0.35F, finishedRecipeConsumer);
        foodSmeltingRecipes("cooked_lionfish", com.github.L_Ender.cataclysm.init.ModItems.LIONFISH.get(), (ItemLike) ModItems.COOKED_LIONFISH.get(), 0.35F, finishedRecipeConsumer);
        foodSmeltingRecipes("cooked_netherite_monstrosity_meat", ModItems.NETHERITE_MONSTROSITY_MEAT.get(), (ItemLike) ModItems.COOKED_NETHERITE_MONSTROSITY_MEAT.get(), 0.35F, finishedRecipeConsumer);
        foodSmeltingRecipes("deepling_meat", ModItems.RAW_DEEPLING_MEAT.get(), (ItemLike) ModItems.DEEPLING_MEAT.get(), 0.35F, finishedRecipeConsumer);
        foodSmeltingRecipes("fried_abyssal_egg", ModBlocks.ABYSSAL_EGG.get(), (ItemLike) ModItems.FRIED_ABYSSAL_EGG.get(), 0.35F, finishedRecipeConsumer);
        foodSmeltingRecipes("raw_brute_deepling_meat", ModItems.RAW_BRUTE_DEEPLING_MEAT.get(), (ItemLike) ModItems.DEEPLING_MEAT.get(), 0.35F, finishedRecipeConsumer);
        foodSmeltingRecipes("raw_warlock_deepling_meat", ModItems.RAW_WARLOCK_DEEPLING_MEAT.get(), (ItemLike) ModItems.DEEPLING_MEAT.get(), 0.35F, finishedRecipeConsumer);
    }

    private static void foodSmeltingRecipes(String name, ItemLike ingredient, ItemLike result, float experience, Consumer<FinishedRecipe> consumer) {
        String namePrefix = (new ResourceLocation("lendersdelight","cook/" + name)).toString();
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(new ItemLike[]{ingredient}), RecipeCategory.FOOD, result, experience, 200).unlockedBy(name, InventoryChangeTrigger.TriggerInstance.hasItems(new ItemLike[]{ingredient})).save(consumer,namePrefix);
        SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(new ItemLike[]{ingredient}), RecipeCategory.FOOD, result, experience, 600).unlockedBy(name, InventoryChangeTrigger.TriggerInstance.hasItems(new ItemLike[]{ingredient})).save(consumer, namePrefix + "_from_campfire_cooking");
        SimpleCookingRecipeBuilder.smoking(Ingredient.of(new ItemLike[]{ingredient}), RecipeCategory.FOOD, result, experience, 100).unlockedBy(name, InventoryChangeTrigger.TriggerInstance.hasItems(new ItemLike[]{ingredient})).save(consumer, namePrefix + "_from_smoking");
    }
}
