package net.chaolux.lendersdelight.registry.menu;

import com.tterrag.registrate.Registrate;
import com.tterrag.registrate.util.entry.MenuEntry;
import net.chaolux.lendersdelight.LendersDelight;
import net.chaolux.lendersdelight.client.gui.PulsatingCraftingTableScreen;
import net.chaolux.lendersdelight.coomon.block.entity.container.PulsatingCraftingTableMenu;

public class ModMenuTypes {
    private static final Registrate REGISTRATE;
    public static final MenuEntry<PulsatingCraftingTableMenu> PULSATING_CRAFTING_TABLE_MENU;
    public static void register() {

    }

    static {
        REGISTRATE= LendersDelight.registrate();
        PULSATING_CRAFTING_TABLE_MENU=REGISTRATE.menu("pulsating_crafting_table",(menuType, i, inventory, friendlyByteBuf) -> new PulsatingCraftingTableMenu(i,inventory,friendlyByteBuf),() -> PulsatingCraftingTableScreen::new).register();
    }


}
