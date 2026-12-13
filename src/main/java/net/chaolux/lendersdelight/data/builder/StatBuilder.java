package net.chaolux.lendersdelight.data.builder;

import com.google.gson.JsonObject;
import net.chaolux.lendersdelight.coomon.stat.StatType;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.Objects;
import java.util.concurrent.CompletableFuture;

public class StatBuilder {
    private ItemLike itemLike;
    private JsonObject jsonObject=new JsonObject();
    private Integer capped;
    private StatBuilder(ItemLike itemLike) {
        this.itemLike= Objects.requireNonNull(itemLike);
    }

    public static StatBuilder set(ItemLike itemLike) {
        return new StatBuilder(itemLike);
    }

    public StatBuilder statBuilder(StatType statType,float value) {
        jsonObject.addProperty(statType.name(),value);
        return this;
    }

    public StatBuilder capped(int value) {
        capped=value;
        return this;
    }

    public CompletableFuture<?> save(PackOutput packOutput,CachedOutput cachedOutput) {
        ResourceLocation resourceLocation=Objects.requireNonNull(ForgeRegistries.ITEMS.getKey(itemLike.asItem()));
        JsonObject object=new JsonObject();
        object.addProperty("item",resourceLocation.toString());
        object.add("stats",jsonObject.deepCopy());
        if(capped != null) object.addProperty("capped",capped);
        return DataProvider.saveStable(cachedOutput,object,packOutput.getOutputFolder(PackOutput.Target.DATA_PACK).resolve(resourceLocation.getNamespace()).resolve("stats").resolve(resourceLocation.getPath() + ".json"));
    }
}
