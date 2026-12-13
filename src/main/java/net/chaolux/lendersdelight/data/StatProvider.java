package net.chaolux.lendersdelight.data;

import net.chaolux.lendersdelight.coomon.stat.StatType;
import net.chaolux.lendersdelight.data.builder.StatBuilder;
import net.chaolux.lendersdelight.registry.item.ModItems;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class StatProvider implements DataProvider {
    private PackOutput packOutput;
    public StatProvider(PackOutput packOutput) {
        this.packOutput=packOutput;
    }

    @Override
    public CompletableFuture<?> run(CachedOutput cachedOutput) {
        List<CompletableFuture<?>> completableFutureList=new ArrayList<>();
        completableFutureList.add(StatBuilder.set(ModItems.AMETHYST_CRAB_MEAT_STICK.get()).statBuilder(StatType.CRIT_CHANCE,0.3f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.AMETHYST_CRAB_SANDWICH.get()).statBuilder(StatType.CRIT_CHANCE,0.5f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.BERSERKER.get()).statBuilder(StatType.JUMP_BOOST,0.3f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.BERSERKER_STICK.get()).statBuilder(StatType.JUMP_BOOST,1.0f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.COOKED_BERSERKER.get()).statBuilder(StatType.JUMP_BOOST,0.5f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.COOKED_CORAL_GOLEM_MEAT.get()).statBuilder(StatType.CRIT_CHANCE,0.5f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.COOKED_CRAB_LEGS.get()).statBuilder(StatType.SWIM_SPEED,0.5f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.COOKED_ENDER_GOLEM_MEAT.get()).statBuilder(StatType.KNOCKBACK_RESISTANCE,0.5f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.COOKED_KOBOLETON_MEAT.get()).statBuilder(StatType.SPEED_BOOST,0.5f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.COOKED_LEVIATHAN.get()).statBuilder(StatType.SWIM_SPEED,7.0f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.COOKED_NETHERITE_MONSTROSITY_MEAT.get()).statBuilder(StatType.ARMOR_BOOST,7.0f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.CORAL_AND_VOID.get()).statBuilder(StatType.ATTACK_SPEED,0.7f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.CORAL_CHUNK_SANDWICH.get()).statBuilder(StatType.SWIM_SPEED,0.7f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.CORAL_GOLEM_MEAT.get()).statBuilder(StatType.CRIT_CHANCE,0.3f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.CRAB_LEGS.get()).statBuilder(StatType.SWIM_SPEED,0.3f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.CRYSTALLIZED_CORAL_PIE_SLICE.get()).statBuilder(StatType.ATTACK_SPEED,0.3f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.CRYSTALLIZED_CORAL_POTATO.get()).statBuilder(StatType.ATTACK_SPEED,0.4f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.CRYSTALLIZED_CORAL_ROLL.get()).statBuilder(StatType.ATTACK_SPEED,0.2f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.DEEPLING_MEAT.get()).statBuilder(StatType.SWIM_SPEED,0.5f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.ENDER_BLOOD.get()).statBuilder(StatType.KNOCKBACK_RESISTANCE,0.7f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.ENDER_BLOOD_GLAZED_MALEDICTUS_HEART.get()).statBuilder(StatType.CRIT_CHANCE,2.5f).statBuilder(StatType.PASSIVE_REGEN,1.0f).statBuilder(StatType.ATTACK_BOOTS,5.0f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.ENDER_GOLEM_MEAT.get()).statBuilder(StatType.KNOCKBACK_RESISTANCE,0.3f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.ENDER_GUARDIAN_CRYSTAL.get()).statBuilder(StatType.SPEED_BOOST,3.0f).statBuilder(StatType.JUMP_BOOST,3.0f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.FRIED_ABYSSAL_EGG.get()).statBuilder(StatType.SWIM_SPEED,10.0f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.GLAZED_REMNANT_SKULL.get()).statBuilder(StatType.SPEED_BOOST,2.5f).statBuilder(StatType.PASSIVE_REGEN,1.0f).statBuilder(StatType.KNOCKBACK_RESISTANCE,2.5f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.GRILLED_LIONFISH.get()).statBuilder(StatType.SWIM_SPEED,1.5f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.HAM_OF_BERSERKER.get()).statBuilder(StatType.JUMP_BOOST,2.5f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.HIPPOCAMTUS.get()).statBuilder(StatType.SWIM_SPEED,0.5f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.HONEY_GLAZED_HORN.get()).statBuilder(StatType.ARMOR_BOOST,2.5f).statBuilder(StatType.JUMP_BOOST,2.5f).statBuilder(StatType.PASSIVE_REGEN,1.0f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.IGNIS.get()).statBuilder(StatType.KNOCKBACK_RESISTANCE,7.0f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.KOBOLETON_MEAT.get()).statBuilder(StatType.SPEED_BOOST,0.3f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.LEVIATHAN.get()).statBuilder(StatType.SWIM_SPEED,5.0f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.LEVIATHAN_AND_ABYSSAL_EGG.get()).statBuilder(StatType.ARMOR_BOOST,2.5f).statBuilder(StatType.PASSIVE_REGEN,1.0f).statBuilder(StatType.SWIM_SPEED,2.5f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.MALEDICTUS_HEART.get()).statBuilder(StatType.ATTACK_BOOTS,7.0f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.MALEDICTUS_HEART_SLICE.get()).statBuilder(StatType.ATTACK_BOOTS,3.5f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.MALEDICTUS_HEART_STEW.get()).statBuilder(StatType.ATTACK_BOOTS,7.5f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.NETHERITE_MONSTROSITY_MEAT.get()).statBuilder(StatType.ARMOR_BOOST,5.0f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.PASTA_WITH_WITHERITE.get()).statBuilder(StatType.ATTACK_SPEED,1.0f).statBuilder(StatType.CRIT_CHANCE,1.0f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.RAW_BRUTE_DEEPLING_MEAT.get()).statBuilder(StatType.SWIM_SPEED,0.3f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.RAW_DEEPLING_MEAT.get()).statBuilder(StatType.SWIM_SPEED,0.3f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.RAW_WARLOCK_DEEPLING_MEAT.get()).statBuilder(StatType.SWIM_SPEED,0.3f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.RED_CORAL_STEW.get()).statBuilder(StatType.SWIM_SPEED,0.7f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.SCYLLA_SNAKE.get()).statBuilder(StatType.ARMOR_BOOST,2.5f).statBuilder(StatType.SWIM_SPEED,2.5f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.SCYLLA_SNAKE_GLAZED_CINDARIA_HAT.get()).statBuilder(StatType.ATTACK_SPEED,2.5f).statBuilder(StatType.CRIT_CHANCE,2.5f).statBuilder(StatType.PASSIVE_REGEN,1.0f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.SEA_MEAT_SALAD.get()).statBuilder(StatType.ATTACK_SPEED,0.7f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.VOID_CUSTARD.get()).statBuilder(StatType.SPEED_BOOST,0.2f).save(packOutput,cachedOutput));
        completableFutureList.add(StatBuilder.set(ModItems.WATCHER_HEART.get()).statBuilder(StatType.ATTACK_SPEED,0.2f).save(packOutput,cachedOutput));
        return CompletableFuture.allOf(completableFutureList.toArray(CompletableFuture[]::new));
    }

    @Override
    public String getName() {
        return "Stat";
    }
}
