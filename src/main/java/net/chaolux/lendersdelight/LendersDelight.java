package net.chaolux.lendersdelight;

import com.mojang.logging.LogUtils;
import com.tterrag.registrate.Registrate;
import com.tterrag.registrate.util.nullness.NonNullSupplier;
import net.chaolux.lendersdelight.compatibility.CompatCreativeTabs;
import net.chaolux.lendersdelight.compatibility.CompatDatapacks;
import net.chaolux.lendersdelight.registry.block.ModBlockEntityTypes;
import net.chaolux.lendersdelight.registry.block.ModBlocks;
import net.chaolux.lendersdelight.registry.crafting.ModRecipeSerializers;
import net.chaolux.lendersdelight.registry.crafting.ModRecipeTypes;
import net.chaolux.lendersdelight.registry.effect.ModEffects;
import net.chaolux.lendersdelight.registry.item.ModCreativeTabs;
import net.chaolux.lendersdelight.registry.item.ModItems;
import net.chaolux.lendersdelight.registry.menu.ModMenuTypes;
import net.chaolux.lendersdelight.registry.stat.ModNetwork;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(LendersDelight.MOD_ID)
public class LendersDelight
{
    public static final String MOD_ID = "lendersdelight";
    private static final Logger LOGGER = LogUtils.getLogger();
    private static final NonNullSupplier<Registrate> REGISTRATE_NON_NULL_SUPPLIER=NonNullSupplier.lazy(() -> Registrate.create(MOD_ID).defaultCreativeTab((ResourceKey<CreativeModeTab>) null));

    public LendersDelight()
    {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.register();
        ModBlocks.register();
        ModNetwork.register();
        ModCreativeTabs.register();
        ModEffects.register();
        ModBlockEntityTypes.register();
        ModMenuTypes.register();
        ModRecipeSerializers.register();
        ModRecipeTypes.register();

        modEventBus.addListener(this::commonSetup);
        MinecraftForge.EVENT_BUS.register(this);
        modEventBus.addListener(this::addCreative);
        modEventBus.addListener(CompatDatapacks::onAddPackFinders);
        ModLoadingContext.get().registerConfig(ModConfig.Type.SERVER, ServerConfig.SPEC);
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.SPEC);

    }

    private void commonSetup(final FMLCommonSetupEvent event)
    {

    }

    private void addCreative(BuildCreativeModeTabContentsEvent event)
    {
        if (event.getTab() == ModCreativeTabs.TAB_LENDERS_DELIGHT.get()) {
            CompatCreativeTabs compatCreativeTabs=new CompatCreativeTabs(event,"cataclysm_delicacies");
            event.accept(ModItems.LEVIATHAN.get());
            event.accept(ModItems.COOKED_LEVIATHAN.get());
            event.accept(ModItems.ENDER_GOLEM_MEAT.get());
            event.accept(ModItems.COOKED_ENDER_GOLEM_MEAT.get());
            event.accept(ModItems.NETHERITE_MONSTROSITY_MEAT.get());
            event.accept(ModItems.COOKED_NETHERITE_MONSTROSITY_MEAT.get());
            event.accept(ModItems.BERSERKER.get());
            event.accept(ModItems.COOKED_BERSERKER.get());
            event.accept(ModItems.RAW_DEEPLING_MEAT.get());
            event.accept(ModItems.RAW_BRUTE_DEEPLING_MEAT.get());
            event.accept(ModItems.RAW_WARLOCK_DEEPLING_MEAT.get());
            event.accept(ModItems.DEEPLING_MEAT.get());
            event.accept(ModItems.CORAL_GOLEM_MEAT.get());
            event.accept(ModItems.COOKED_CORAL_GOLEM_MEAT.get());
            event.accept(ModItems.KOBOLETON_MEAT.get());
            event.accept(ModItems.COOKED_KOBOLETON_MEAT.get());
            event.accept(ModItems.CRAB_LEGS.get());
            event.accept(ModItems.COOKED_CRAB_LEGS.get());
            event.accept(ModItems.MALEDICTUS_HEART.get());
            event.accept(ModItems.MALEDICTUS_HEART_SLICE.get());
            event.accept(ModItems.COOKED_AMETHYST_CRAB_MEAT.get());
            event.accept(ModItems.AMETHYST_CRAB_MEAT_SLICE.get());
            event.accept(ModItems.COOKED_AMETHYST_CRAB_MEAT_SLICE.get());
            event.accept(ModItems.COOKED_LIONFISH.get());
            event.accept(ModItems.LIONFISH_SLICE.get());
            event.accept(ModItems.CORAL_CHUNK_RED_SLICE.get());
            event.accept(ModItems.ENDER_GUARDIAN_CRYSTAL.get());
            event.accept(ModItems.IGNIS.get());
            event.accept(ModItems.WATCHER_HEART.get());
            event.accept(ModItems.CINDARIA_HAT.get());
            event.accept(ModItems.HIPPOCAMTUS.get());
            event.accept(ModItems.SYMBIOCTO_TENTACLE.get());
            event.accept(ModItems.URCHINKIN.get());
            event.accept(ModItems.SCYLLA_SNAKE.get());
            event.accept(ModItems.CRYSTALLIZED_CORAL_PIE.get());
            event.accept(ModItems.CRYSTALLIZED_CORAL_PIE_SLICE.get());
            event.accept(ModItems.VOID_CUSTARD.get());
            event.accept(ModItems.ENDER_BLOOD.get());
            event.accept(ModItems.FRIED_ABYSSAL_EGG.get());
            event.accept(ModItems.BERSERKER_STICK.get());
            event.accept(ModItems.VOID_POPSICLE.get());
            event.accept(ModItems.AMETHYST_CRAB_MEAT_STICK.get());
            event.accept(ModItems.CRYSTALLIZED_CORAL_POTATO.get());
            event.accept(ModItems.CRYSTALLIZED_CORAL_ROLL.get());
            event.accept(ModItems.LIONFISH_ROLL.get());
            event.accept(ModItems.AMETHYST_CRAB_SANDWICH.get());
            event.accept(ModItems.CORAL_CHUNK_SANDWICH.get());
            event.accept(ModItems.MALEDICTUS_HEART_STEW.get());
            event.accept(ModItems.GRILLED_LIONFISH.get());
            event.accept(ModItems.CORAL_AND_VOID.get());
            event.accept(ModItems.HAM_OF_BERSERKER.get());
            event.accept(ModItems.RED_CORAL_STEW.get());
            event.accept(ModItems.SEA_MEAT_SALAD.get());
            event.accept(ModItems.URCHINKIN_PUMPKIN.get());
            event.accept(ModItems.KOBOLETON_PUMPKIN.get());
            event.accept(ModItems.GLAZED_REMNANT_SKULL.get());
            event.accept(ModItems.PASTA_WITH_WITHERITE.get());
            event.accept(ModItems.ENDER_BLOOD_GLAZED_MALEDICTUS_HEART.get());
            event.accept(ModItems.HONEY_GLAZED_HORN.get());
            event.accept(ModItems.LEVIATHAN_AND_ABYSSAL_EGG.get());
            event.accept(ModItems.SCYLLA_SNAKE_GLAZED_CINDARIA_HAT.get());
            event.accept(ModItems.IMPROVED_DOG_FOOD.get());
            event.accept(ModItems.ABYSSAL_KNIFE.get());
            event.accept(ModItems.ANCIENT_KNIFE.get());
            event.accept(ModItems.BLACK_STEEL_KNIFE.get());
            compatCreativeTabs.accept(ModItems.IGNITIUM_KNIFE);
            compatCreativeTabs.accept(ModItems.WITHERITE_KNIFE);
            compatCreativeTabs.accept(ModItems.CURSIUM_KNIFE);
            event.accept(ModItems.LACRIME_ANCHOR_KNIFE.get());
            event.accept(ModItems.MIST_KEY.get());
            event.accept(ModItems.MIST_FRAGMENT.get());
            event.accept(ModItems.DRUID_KEY.get());
            event.accept(ModItems.DRUID_STAFF.get());
            event.accept(ModItems.MANDRAKE_LEAF.get());
            event.accept(ModItems.MANYFACE_KEY.get());
            event.accept(ModItems.MYCELIUM_KEY.get());
            event.accept(ModItems.MUTAGENIC_MUSHROOM.get());
            event.accept(ModItems.TEA_MUSHROOM.get());
            event.accept(ModItems.BANQUET_CHICKEN_KEY.get());
            event.accept(ModItems.CHICKEN_PIECE.get());
            event.accept(ModItems.STAGE_KEY.get());
            event.accept(ModItems.SPIRIT_STICK.get());
            event.accept(ModItems.SPIRIT_INGOT.get());
            event.accept(ModItems.MIRROR_FRAGMENT.get());
            event.accept(ModItems.MIRROR_INGOT.get());
            event.accept(ModItems.TIME_SHARD.get());
            event.accept(ModItems.CLOWN_MASK.get());

            event.accept(ModBlocks.WHITE_MARBLE.get());
            event.accept(ModBlocks.WHITE_MARBLE_BRICKS.get());
            event.accept(ModBlocks.ETERNAL_LEAVES.get());
            event.accept(ModBlocks.PULSATING_CRAFTING_TABLE.get());
            event.accept(ModBlocks.EDIBLE_MEAT_BLOCK.get());
            event.accept(ModBlocks.HUNGER_BLOCK.get());
            event.accept(ModBlocks.PALE_WALL_MUSHROOM.get());
            event.accept(ModBlocks.CRIMSON_WALL_MUSHROOM.get());
            event.accept(ModBlocks.FACE_HAPPY.get());
            event.accept(ModBlocks.FACE_ANGRY.get());
            event.accept(ModBlocks.FACE_SAD.get());
            event.accept(ModBlocks.FACE_FEARFUL.get());
            event.accept(ModBlocks.FACE_NEUTRAL.get());
            event.accept(ModBlocks.PASTEL_WHITE_STONE.get());
            event.accept(ModBlocks.PASTEL_ORANGE_STONE.get());
            event.accept(ModBlocks.PASTEL_MAGENTA_STONE.get());
            event.accept(ModBlocks.PASTEL_LIGHT_BLUE_STONE.get());
            event.accept(ModBlocks.PASTEL_YELLOW_STONE.get());
            event.accept(ModBlocks.PASTEL_LIME_STONE.get());
            event.accept(ModBlocks.PASTEL_PINK_STONE.get());
            event.accept(ModBlocks.PASTEL_GRAY_STONE.get());
            event.accept(ModBlocks.PASTEL_LIGHT_GRAY_STONE.get());
            event.accept(ModBlocks.PASTEL_CYAN_STONE.get());
            event.accept(ModBlocks.PASTEL_PURPLE_STONE.get());
            event.accept(ModBlocks.PASTEL_BLUE_STONE.get());
            event.accept(ModBlocks.PASTEL_BROWN_STONE.get());
            event.accept(ModBlocks.PASTEL_GREEN_STONE.get());
            event.accept(ModBlocks.PASTEL_RED_STONE.get());
            event.accept(ModBlocks.PASTEL_BLACK_STONE.get());
        }
    }

    public static Registrate registrate() {
        return REGISTRATE_NON_NULL_SUPPLIER.get();
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }

    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents
    {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event)
        {
        }
    }
}
