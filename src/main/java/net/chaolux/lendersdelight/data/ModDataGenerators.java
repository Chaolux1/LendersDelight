package net.chaolux.lendersdelight.data;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.tterrag.registrate.providers.ProviderType;
import net.chaolux.lendersdelight.LendersDelight;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;
import net.minecraftforge.fml.core.ModStateProvider;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.function.BiConsumer;

@EventBusSubscriber(modid = "lendersdelight", bus = Bus.MOD)
public class ModDataGenerators {
    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        set();
        DataGenerator dataGenerator=event.getGenerator();
        PackOutput packOutput=dataGenerator.getPackOutput();
        BlockTags blockTags=dataGenerator.addProvider(event.includeServer(),new BlockTags(packOutput,event.getLookupProvider(),event.getExistingFileHelper()));
        dataGenerator.addProvider(event.includeServer(),new Recipes(packOutput));
        dataGenerator.addProvider(event.includeServer(),new StatProvider(packOutput));
        dataGenerator.addProvider(event.includeServer(),new ItemTags(packOutput,event.getLookupProvider(),blockTags.contentsGetter(),event.getExistingFileHelper()));
    }

    private static void set() {
        LendersDelight.registrate().addDataGenerator(ProviderType.LANG,registrateLangProvider -> provide("tooltip",registrateLangProvider::add));
    }

    private static void provide(String string, BiConsumer<String,String> stringStringBiConsumer) {
        String strings="/assets/lendersdelight/lang/default/" + string + ".json";
        InputStream inputStream=ModDataGenerators.class.getResourceAsStream(strings);
        try(InputStreamReader inputStreamReader=new InputStreamReader(inputStream,StandardCharsets.UTF_8)) {
            JsonObject jsonObject=JsonParser.parseReader(inputStreamReader).getAsJsonObject();
            jsonObject.entrySet().forEach(stringJsonElementEntry -> stringStringBiConsumer.accept(stringJsonElementEntry.getKey(),stringJsonElementEntry.getValue().getAsString()));
        } catch (IOException ioException) {
            throw new IllegalStateException(ioException);
        }
    }


}
