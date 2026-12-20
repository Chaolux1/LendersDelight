package net.chaolux.lendersdelight.coomon.event;

import net.chaolux.lendersdelight.registry.effect.ModEffects;
import net.chaolux.lendersdelight.registry.item.ModItems;
import net.chaolux.lendersdelight.registry.tag.ModTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;

@EventBusSubscriber(modid = "lendersdelight", bus = Bus.FORGE)
public class BanquetEvents {
    @SubscribeEvent
    public static void onRightClick(PlayerInteractEvent.RightClickItem rightClickItem) {
        Player player=rightClickItem.getEntity();
        ItemStack itemStack=rightClickItem.getItemStack();
        if(itemStack.isEmpty()) return;
        if(player.hasEffect(ModEffects.FUNGAL_MADNESS.get())) {
            if(itemStack.isEdible() && !itemStack.is(ModTags.Items.MUSHROOMS)) {
                rightClickItem.setCancellationResult(InteractionResult.FAIL);
                rightClickItem.setCanceled(true);
                return;
            }
            if(itemStack.is(Items.RED_MUSHROOM) || itemStack.is(Items.BROWN_MUSHROOM)) {
                if(!player.level().isClientSide && player.canEat(false)) {
                    player.getFoodData().eat(1,0.0f);
                    if(!player.getAbilities().instabuild) itemStack.shrink(1);
                }
                rightClickItem.setCancellationResult(InteractionResult.sidedSuccess(player.level().isClientSide));
                rightClickItem.setCanceled(true);
                return;
            }
        }
        if(player.hasEffect(ModEffects.GOLDEN_BURGER.get()) && itemStack.isEdible()) {
            FoodProperties foodProperties=itemStack.getFoodProperties(player);
            if(foodProperties != null && !player.canEat(foodProperties.canAlwaysEat()) && !player.getCooldowns().isOnCooldown(itemStack.getItem())) {
                player.startUsingItem(rightClickItem.getHand());
                rightClickItem.setCancellationResult(InteractionResult.CONSUME);
                rightClickItem.setCanceled(true);
            }
        }
    }
}
