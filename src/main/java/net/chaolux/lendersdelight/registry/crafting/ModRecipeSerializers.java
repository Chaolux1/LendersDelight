package net.chaolux.lendersdelight.registry.crafting;

import com.tterrag.registrate.Registrate;
import com.tterrag.registrate.util.entry.RegistryEntry;
import net.chaolux.lendersdelight.LendersDelight;
import net.chaolux.lendersdelight.coomon.crafting.PulsatingCraftingTableRecipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;

public class ModRecipeSerializers {
    private static final Registrate REGISTRATE;
    public static final RegistryEntry<RecipeSerializer<PulsatingCraftingTableRecipe>> PULSATING_SERIALIZER;

    public static void register() {

    }

    static {
        REGISTRATE= LendersDelight.registrate();
        PULSATING_SERIALIZER=REGISTRATE.simple("pulsating",Registries.RECIPE_SERIALIZER,PulsatingCraftingTableRecipe.Serializer::new);
    }
}
