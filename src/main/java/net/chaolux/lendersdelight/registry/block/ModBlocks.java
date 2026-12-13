package net.chaolux.lendersdelight.registry.block;

import com.tterrag.registrate.Registrate;
import com.tterrag.registrate.util.entry.BlockEntry;
import net.chaolux.lendersdelight.LendersDelight;
import net.chaolux.lendersdelight.registry.item.ModItems;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CakeBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import vectorwing.farmersdelight.common.block.PieBlock;

public class ModBlocks {
    public static final Registrate REGISTRATE;
    public static final BlockEntry<PieBlock> CRYSTALLIZED_CORAL_PIE;

    public static void register() {

    }

    static {
        REGISTRATE= LendersDelight.registrate();
        CRYSTALLIZED_CORAL_PIE = REGISTRATE.block("crystallized_coral_pie", properties -> new PieBlock(BlockBehaviour.Properties.copy(Blocks.CAKE).noLootTable(), () -> ModItems.CRYSTALLIZED_CORAL_PIE_SLICE.get())).blockstate((blockPieBlockDataGenContext, registrateBlockstateProvider) -> {}).register();

    }
}
