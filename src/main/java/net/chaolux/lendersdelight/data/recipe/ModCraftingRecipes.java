package net.chaolux.lendersdelight.data.recipe;

import net.chaolux.lendersdelight.registry.item.ModItems;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import vectorwing.farmersdelight.common.tag.CommonTags;

import java.util.function.Consumer;

public class ModCraftingRecipes {

    public static void register(Consumer<FinishedRecipe> finishedRecipeConsumer) {
        recipesCraftedMeals(finishedRecipeConsumer);
        recipesTools(finishedRecipeConsumer);
    }

    public static void recipesCraftedMeals(Consumer<FinishedRecipe> finishedRecipeConsumer) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.AMETHYST_CRAB_SANDWICH.get()).requires(CommonTags.Items.BREAD).requires(ModItems.COOKED_AMETHYST_CRAB_MEAT.get()).requires(CommonTags.Items.SALAD_INGREDIENTS).requires(CommonTags.Items.CROPS_TOMATO).unlockedBy("has_cooked_amethyst_crab_meat", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.COOKED_AMETHYST_CRAB_MEAT.get())).save(finishedRecipeConsumer);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.CORAL_CHUNK_SANDWICH.get()).requires(CommonTags.Items.BREAD).requires(com.github.L_Ender.cataclysm.init.ModItems.CORAL_CHUNK.get()).requires(CommonTags.Items.SALAD_INGREDIENTS).requires(CommonTags.Items.CROPS_TOMATO).unlockedBy("has_coral_chunk", InventoryChangeTrigger.TriggerInstance.hasItems(com.github.L_Ender.cataclysm.init.ModItems.CORAL_CHUNK.get())).save(finishedRecipeConsumer);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.CRYSTALLIZED_CORAL_ROLL.get()).requires(com.github.L_Ender.cataclysm.init.ModItems.CRYSTALLIZED_CORAL_FRAGMENTS.get()).requires(Items.DRIED_KELP).unlockedBy("has_crystallized_coral_fragment", InventoryChangeTrigger.TriggerInstance.hasItems(com.github.L_Ender.cataclysm.init.ModItems.CRYSTALLIZED_CORAL_FRAGMENTS.get())).save(finishedRecipeConsumer);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.HONEY_GLAZED_HORN.get()).requires(Items.SWEET_BERRIES,4).requires(Items.HONEY_BOTTLE).requires(com.github.L_Ender.cataclysm.init.ModItems.MONSTROUS_HORN.get()).requires(vectorwing.farmersdelight.common.registry.ModItems.RICE.get(),2).requires(Items.BOWL).unlockedBy("has_sweet_berries", InventoryChangeTrigger.TriggerInstance.hasItems(Items.SWEET_BERRIES)).save(finishedRecipeConsumer);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, ModItems.LIONFISH_ROLL.get(),2).requires(ModItems.LIONFISH_SLICE.get(),2).requires(vectorwing.farmersdelight.common.registry.ModItems.COOKED_RICE.get()).unlockedBy("has_lionfish_slice", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.LIONFISH_SLICE.get())).save(finishedRecipeConsumer);
        ShapedRecipeBuilder.shaped(RecipeCategory.FOOD,ModItems.CRYSTALLIZED_CORAL_PIE.get()).pattern("###").pattern("aaa").pattern("xOx").define('#',Items.WHEAT).define('O', vectorwing.farmersdelight.common.registry.ModItems.PIE_CRUST.get()).define('a', com.github.L_Ender.cataclysm.init.ModItems.CRYSTALLIZED_CORAL.get()).define('x',Items.SUGAR).unlockedBy("has_wheat",InventoryChangeTrigger.TriggerInstance.hasItems(Items.WHEAT)).save(finishedRecipeConsumer);
        ShapedRecipeBuilder.shaped(RecipeCategory.FOOD,ModItems.CRYSTALLIZED_CORAL_PIE.get()).pattern("##").pattern("##").define('#',ModItems.CRYSTALLIZED_CORAL_PIE_SLICE.get()).unlockedBy("has_crystallized_coral_pie_slice",InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.CRYSTALLIZED_CORAL_PIE_SLICE.get())).save(finishedRecipeConsumer,"lendersdelight:crystallized_coral_pie_from_slices");
    }

    public static void recipesTools(Consumer<FinishedRecipe> finishedRecipeConsumer) {
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, (ItemLike) ModItems.ABYSSAL_KNIFE.get()).pattern("m").pattern("s").define('m', com.github.L_Ender.cataclysm.init.ModItems.ABYSSAL_SACRIFICE.get()).define('s', Items.STICK).unlockedBy("has_stick", InventoryChangeTrigger.TriggerInstance.hasItems(new ItemLike[]{Items.STICK})).save(finishedRecipeConsumer);
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, (ItemLike) ModItems.ANCIENT_KNIFE.get()).pattern("m").pattern("s").define('m', com.github.L_Ender.cataclysm.init.ModItems.ANCIENT_METAL_INGOT.get()).define('s', Items.STICK).unlockedBy("has_stick", InventoryChangeTrigger.TriggerInstance.hasItems(new ItemLike[]{Items.STICK})).save(finishedRecipeConsumer);
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, (ItemLike) ModItems.BLACK_STEEL_KNIFE.get()).pattern("m").pattern("s").define('m', com.github.L_Ender.cataclysm.init.ModItems.BLACK_STEEL_INGOT.get()).define('s', Items.STICK).unlockedBy("has_stick", InventoryChangeTrigger.TriggerInstance.hasItems(new ItemLike[]{Items.STICK})).save(finishedRecipeConsumer);
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, (ItemLike) ModItems.CURSIUM_KNIFE.get()).pattern("m").pattern("s").define('m', com.github.L_Ender.cataclysm.init.ModItems.CURSIUM_INGOT.get()).define('s', Items.STICK).unlockedBy("has_stick", InventoryChangeTrigger.TriggerInstance.hasItems(new ItemLike[]{Items.STICK})).save(finishedRecipeConsumer);
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, (ItemLike) ModItems.IGNITIUM_KNIFE.get()).pattern("m").pattern("s").define('m', com.github.L_Ender.cataclysm.init.ModItems.IGNITIUM_INGOT.get()).define('s', Items.STICK).unlockedBy("has_stick", InventoryChangeTrigger.TriggerInstance.hasItems(new ItemLike[]{Items.STICK})).save(finishedRecipeConsumer);
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, (ItemLike) ModItems.LACRIME_ANCHOR_KNIFE.get()).pattern("m").pattern("s").define('m', com.github.L_Ender.cataclysm.init.ModItems.LACRIMA.get()).define('s', Items.STICK).unlockedBy("has_stick", InventoryChangeTrigger.TriggerInstance.hasItems(new ItemLike[]{Items.STICK})).save(finishedRecipeConsumer);
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, (ItemLike) ModItems.WITHERITE_KNIFE.get()).pattern("m").pattern("s").define('m', com.github.L_Ender.cataclysm.init.ModItems.WITHERITE_INGOT.get()).define('s', Items.STICK).unlockedBy("has_stick", InventoryChangeTrigger.TriggerInstance.hasItems(new ItemLike[]{Items.STICK})).save(finishedRecipeConsumer);

    }
}
