package net.chaolux.lendersdelight.data.builder;

import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

public class PulsatingRecipeBuilder {
    private Item item;
    private int value;
    private List<Ingredient> ingredientList=new ArrayList<>();
    private int data;
    private PulsatingRecipeBuilder(ItemLike itemLike,int value) {
        this.item=itemLike.asItem();
        this.value=value;
    }

    public static PulsatingRecipeBuilder pulsatingRecipeBuilder(ItemLike itemLike) {
        return pulsatingRecipeBuilder(itemLike,1);
    }

    public static PulsatingRecipeBuilder pulsatingRecipeBuilder(ItemLike itemLike,int value) {
        return new PulsatingRecipeBuilder(itemLike,value);
    }

    public PulsatingRecipeBuilder recipeBuilder(TagKey<Item> itemTagKey) {
        return recipeBuilder(Ingredient.of(itemTagKey));
    }

    public PulsatingRecipeBuilder recipeBuilder(ItemLike itemLike) {
        return recipeBuilder(itemLike,1);
    }

    public PulsatingRecipeBuilder recipeBuilder(ItemLike itemLike,int value) {
        for (int index=0;index < value;index++) {
            recipeBuilder(Ingredient.of(itemLike));
        }
        return this;
    }

    public PulsatingRecipeBuilder recipeBuilder(Ingredient ingredient) {
        ingredientList.add(Objects.requireNonNull(ingredient));
        return this;
    }

    public PulsatingRecipeBuilder repair(int value) {
        data=value;
        return this;
    }

    public void save(Consumer<FinishedRecipe> finishedRecipeConsumer) {
        ResourceLocation resourceLocation=Objects.requireNonNull(ForgeRegistries.ITEMS.getKey(item));
        save(finishedRecipeConsumer,new ResourceLocation("lendersdelight","pulsating/" + resourceLocation.getPath()));
    }

    public void save(Consumer<FinishedRecipe> finishedRecipeConsumer,ResourceLocation resourceLocation) {
        finishedRecipeConsumer.accept(new Result(resourceLocation,item,value,List.copyOf(ingredientList),data));
    }
}


