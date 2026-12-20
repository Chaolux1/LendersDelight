package net.chaolux.lendersdelight.coomon.crafting;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.chaolux.lendersdelight.LendersDelight;
import net.chaolux.lendersdelight.registry.crafting.ModRecipeSerializers;
import net.chaolux.lendersdelight.registry.crafting.ModRecipeTypes;
import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.crafting.CraftingHelper;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

public class PulsatingCraftingTableRecipe implements Recipe<Container> {
    private ResourceLocation resourceLocation;
    private NonNullList<Ingredient> ingredientNonNullList;
    private ItemStack itemStack;
    private int value;
    private boolean data;
    public PulsatingCraftingTableRecipe(ResourceLocation resourceLocation,NonNullList<Ingredient> ingredientNonNullList,ItemStack itemStack,int value,boolean data) {
        this.resourceLocation=resourceLocation;
        this.ingredientNonNullList=ingredientNonNullList;
        this.itemStack=itemStack;
        this.value=value;
        this.data=data;
    }

    @Override
    public boolean matches(Container container, Level level) {
        List<ItemStack> itemStackList=new ArrayList<>();
        for(int index=0;index < container.getContainerSize();index++) {
            ItemStack stack=container.getItem(index);
            if(!stack.isEmpty()) itemStackList.add(stack);
        }
        if(itemStackList.size() != ingredientNonNullList.size()) return false;
        if(data && itemStackList.stream().noneMatch(stack -> stack.is(itemStack.getItem()) && stack.isDamaged())) return false;
        return match(0,itemStackList,new boolean[itemStackList.size()]);
    }

    @Override
    public ItemStack assemble(Container container, RegistryAccess registryAccess) {
        if(!data) return itemStack.copy();
        for(int index=0;index < container.getContainerSize();index++) {
            ItemStack stack=container.getItem(index);
            if(stack.isDamaged() && stack.is(itemStack.getItem())) {
                ItemStack itemStacks=stack.copy();
                itemStacks.setCount(1);
                itemStacks.setDamageValue(Math.max(0,itemStacks.getDamageValue() - value));
                return itemStacks;
            }
        }
        return ItemStack.EMPTY;
    }

    @Override
    public boolean canCraftInDimensions(int width,int height) {
        return width * height >= 8;
    }

    @Override
    public ItemStack getResultItem(RegistryAccess registryAccess) {
        return itemStack.copy();
    }

    @Override
    public ResourceLocation getId() {
        return resourceLocation;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModRecipeSerializers.PULSATING_SERIALIZER.get();
    }

    @Override
    public RecipeType<?> getType() {
        return ModRecipeTypes.PULSATING_TYPE.get();
    }

    @Override
    public NonNullList<Ingredient> getIngredients() {
        return ingredientNonNullList;
    }

    @Override
    public boolean isSpecial() {
        return true;
    }

    private boolean match(int values,List<ItemStack> itemStackList,boolean[] indexValue) {
        if(values == ingredientNonNullList.size()) return true;
        for(int index=0;index < itemStackList.size();index++) {
            if(!indexValue[index] && ingredientNonNullList.get(values).test(itemStackList.get(index))) {
                indexValue[index] =true;
                if(match(values + 1,itemStackList,indexValue)) return true;
                indexValue[index]=false;
            }
        }
        return false;
    }

    public static class Serializer implements RecipeSerializer<PulsatingCraftingTableRecipe> {
        public PulsatingCraftingTableRecipe fromJson(ResourceLocation resourceLocation, JsonObject jsonObject) {
            JsonArray jsonArray= GsonHelper.getAsJsonArray(jsonObject,"ingredients");
            NonNullList<Ingredient> ingredients=NonNullList.create();
            for(JsonElement jsonElement : jsonArray) {
                ingredients.add(Ingredient.fromJson(jsonElement));
            }
            ItemStack stack= CraftingHelper.getItemStack(GsonHelper.getAsJsonObject(jsonObject,"result"),true);
            boolean data=GsonHelper.getAsBoolean(jsonObject,"repair",false);
            int value=GsonHelper.getAsInt(jsonObject,"value",0);
            return new PulsatingCraftingTableRecipe(resourceLocation,ingredients,stack,value,data);
        }

        @Nullable
        public PulsatingCraftingTableRecipe fromNetwork(ResourceLocation resourceLocation, FriendlyByteBuf friendlyByteBuf) {
            int indexValue=friendlyByteBuf.readVarInt();
            NonNullList<Ingredient> ingredients=NonNullList.create();
            for(int index=0;index < indexValue;index++) {
                ingredients.add(Ingredient.fromNetwork(friendlyByteBuf));
            }
            ItemStack stack=friendlyByteBuf.readItem();
            int value=friendlyByteBuf.readVarInt();
            boolean data=friendlyByteBuf.readBoolean();
            return new PulsatingCraftingTableRecipe(resourceLocation,ingredients,stack,value,data);
        }

        @Override
        public void toNetwork(FriendlyByteBuf friendlyByteBuf,PulsatingCraftingTableRecipe pulsatingCraftingTableRecipe) {
            friendlyByteBuf.writeVarInt(pulsatingCraftingTableRecipe.ingredientNonNullList.size());
            for (Ingredient ingredient : pulsatingCraftingTableRecipe.ingredientNonNullList) {
                ingredient.toNetwork(friendlyByteBuf);
            }
            friendlyByteBuf.writeItem(pulsatingCraftingTableRecipe.itemStack);
            friendlyByteBuf.writeVarInt(pulsatingCraftingTableRecipe.value);
            friendlyByteBuf.writeBoolean(pulsatingCraftingTableRecipe.data);
        }
    }


}
