package net.chaolux.lendersdelight.compatibility;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class CompatCreativeTabs {
    private final BuildCreativeModeTabContentsEvent buildCreativeModeTabContentsEvent;
    private final String string;
    public CompatCreativeTabs(BuildCreativeModeTabContentsEvent buildCreativeModeTabContentsEvent,String string) {
        this.buildCreativeModeTabContentsEvent=buildCreativeModeTabContentsEvent;
        this.string=string;
    }

    public void accept(Supplier<? extends ItemLike> itemRegistryObject) {
        if(!CompatManager.isPrefer(string)) buildCreativeModeTabContentsEvent.accept(itemRegistryObject);
    }
}
