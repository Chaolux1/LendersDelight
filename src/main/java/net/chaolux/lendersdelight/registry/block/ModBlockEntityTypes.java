package net.chaolux.lendersdelight.registry.block;

import com.tterrag.registrate.Registrate;
import com.tterrag.registrate.util.entry.BlockEntityEntry;
import net.chaolux.lendersdelight.LendersDelight;
import net.chaolux.lendersdelight.coomon.block.entity.PulsatingCraftingTableBlockEntity;

public class ModBlockEntityTypes {
    private static final Registrate REGISTRATE;
    public static final BlockEntityEntry<PulsatingCraftingTableBlockEntity> PULSATING_CRAFTING_TABLE_BLOCK_ENTITY;

    public static void register() {

    }

    static {
        REGISTRATE= LendersDelight.registrate();
        PULSATING_CRAFTING_TABLE_BLOCK_ENTITY=REGISTRATE.blockEntity("pulsating_crafting_table",PulsatingCraftingTableBlockEntity::new).validBlocks(ModBlocks.PULSATING_CRAFTING_TABLE).register();
    }
}
