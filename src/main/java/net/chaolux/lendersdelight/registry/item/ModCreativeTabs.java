package net.chaolux.lendersdelight.registry.item;

import com.tterrag.registrate.Registrate;
import com.tterrag.registrate.util.entry.RegistryEntry;
import net.chaolux.lendersdelight.LendersDelight;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;

public class ModCreativeTabs {
    private static final Registrate REGISTRATE;
    public static final RegistryEntry<CreativeModeTab> TAB_LENDERS_DELIGHT;
    public static void register() {

    }

    static {
        REGISTRATE= LendersDelight.registrate();
        TAB_LENDERS_DELIGHT=REGISTRATE.simple("lendersdelight", Registries.CREATIVE_MODE_TAB,() -> CreativeModeTab.builder().title(Component.translatable("itemGroup.lendersdelight")).icon(() -> ModItems.CRYSTALLIZED_CORAL_PIE.asStack()).build());
    }
}
