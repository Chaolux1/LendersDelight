package net.chaolux.lendersdelight;

import com.mojang.logging.LogUtils;
import com.tterrag.registrate.Registrate;
import com.tterrag.registrate.util.nullness.NonNullSupplier;
import net.chaolux.lendersdelight.compatibility.CompatCreativeTabs;
import net.chaolux.lendersdelight.compatibility.CompatDatapacks;
import net.chaolux.lendersdelight.registry.block.ModBlocks;
import net.chaolux.lendersdelight.registry.item.ModItems;
import net.chaolux.lendersdelight.registry.stat.ModNetwork;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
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
        if (event.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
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
        }
        if (event.getTabKey() == CreativeModeTabs.COMBAT) {
            CompatCreativeTabs compatCreativeTabs=new CompatCreativeTabs(event,"cataclysm_delicacies");
            event.accept(ModItems.ABYSSAL_KNIFE.get());
            event.accept(ModItems.ANCIENT_KNIFE.get());
            event.accept(ModItems.BLACK_STEEL_KNIFE.get());
            compatCreativeTabs.accept(ModItems.IGNITIUM_KNIFE);
            compatCreativeTabs.accept(ModItems.WITHERITE_KNIFE);
            compatCreativeTabs.accept(ModItems.CURSIUM_KNIFE);
            event.accept(ModItems.LACRIMA_ANCHOR_KNIFE.get());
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
