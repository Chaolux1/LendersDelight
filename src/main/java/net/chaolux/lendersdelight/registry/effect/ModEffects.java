package net.chaolux.lendersdelight.registry.effect;

import com.tterrag.registrate.Registrate;
import com.tterrag.registrate.util.entry.RegistryEntry;
import net.chaolux.lendersdelight.LendersDelight;
import net.chaolux.lendersdelight.coomon.effect.FlowerPoisonEffect;
import net.chaolux.lendersdelight.coomon.effect.FungalMadnessEffect;
import net.chaolux.lendersdelight.coomon.effect.GoldenBurgerEffect;
import net.chaolux.lendersdelight.coomon.effect.PlayfulRootsEffect;
import net.minecraft.core.registries.Registries;

public class ModEffects {
    private static final Registrate REGISTRATE;
    public static final RegistryEntry<FlowerPoisonEffect> FLOWER_POISON;
    public static final RegistryEntry<GoldenBurgerEffect> GOLDEN_BURGER;
    public static final RegistryEntry<FungalMadnessEffect> FUNGAL_MADNESS;
    public static final RegistryEntry<PlayfulRootsEffect> PLAYFUL_ROOTS;

    public static void register() {

    }

    static {
        REGISTRATE= LendersDelight.registrate();
        FLOWER_POISON=REGISTRATE.simple("flower_poison", Registries.MOB_EFFECT,FlowerPoisonEffect::new);
        GOLDEN_BURGER=REGISTRATE.simple("golden_burger",Registries.MOB_EFFECT,GoldenBurgerEffect::new);
        FUNGAL_MADNESS=REGISTRATE.simple("fungal_madness",Registries.MOB_EFFECT,FungalMadnessEffect::new);
        PLAYFUL_ROOTS=REGISTRATE.simple("playful_roots",Registries.MOB_EFFECT,PlayfulRootsEffect::new);
    }
}
