package net.chaolux.lendersdelight.registry.crafting;

import com.tterrag.registrate.Registrate;
import com.tterrag.registrate.util.entry.RegistryEntry;
import net.chaolux.lendersdelight.LendersDelight;
import net.chaolux.lendersdelight.coomon.crafting.PulsatingCraftingTableRecipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeType;

public class ModRecipeTypes {
    private static final Registrate REGISTRATE;
    public static final RegistryEntry<RecipeType<PulsatingCraftingTableRecipe>> PULSATING_TYPE;

    public static void register() {

    }

    static {
        REGISTRATE= LendersDelight.registrate();
        PULSATING_TYPE=REGISTRATE.simple("pulsating", Registries.RECIPE_TYPE,() -> new RecipeType<PulsatingCraftingTableRecipe>() {
            @Override
            public String toString() {
                return "lendersdelight:pulsating";
            }
        });
    }
}
