package net.chaolux.lendersdelight.data.builder;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.chaolux.lendersdelight.registry.crafting.ModRecipeSerializers;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraftforge.registries.ForgeRegistries;

import javax.annotation.Nullable;
import java.util.List;
import java.util.Objects;

public record Result(ResourceLocation resourceLocation, Item item, int value, List<Ingredient> ingredientList,int data) implements FinishedRecipe {
    @Override
    public void serializeRecipeData(JsonObject jsonObject) {
        JsonArray jsonArray=new JsonArray();
        ingredientList.forEach(ingredient -> jsonArray.add(ingredient.toJson()));
        jsonObject.add("ingredients",jsonArray);
        JsonObject object=new JsonObject();
        object.addProperty("item", Objects.requireNonNull(ForgeRegistries.ITEMS.getKey(item)).toString());
        object.addProperty("count",value);
        jsonObject.add("result",object);
        if(data > 0) {
            jsonObject.addProperty("repair", true);
            jsonObject.addProperty("value", data);
        }
    }

    @Override
    public ResourceLocation getId() {
        return resourceLocation;
    }

    @Override
    public RecipeSerializer<?> getType() {
        return ModRecipeSerializers.PULSATING_SERIALIZER.get();
    }

    @Nullable
    @Override
    public JsonObject serializeAdvancement() {
        return null;
    }

    @Nullable
    @Override
    public ResourceLocation getAdvancementId() {
        return null;
    }
}
