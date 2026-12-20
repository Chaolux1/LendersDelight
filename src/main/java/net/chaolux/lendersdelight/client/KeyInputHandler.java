package net.chaolux.lendersdelight.client;

import net.chaolux.lendersdelight.ServerConfig;
import net.chaolux.lendersdelight.client.gui.PlayerStatScreen;
import net.chaolux.lendersdelight.coomon.stat.StatReloadListener;
import net.chaolux.lendersdelight.registry.effect.ModEffects;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.Input;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.client.event.MovementInputUpdateEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;

@EventBusSubscriber(modid = "lendersdelight", bus = Bus.FORGE,value = Dist.CLIENT)
public class KeyInputHandler {
    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent clientTickEvent) {
        if(clientTickEvent.phase != TickEvent.Phase.END) return;
        while (ClientKeyBind.OPEN_STAT.consumeClick()) {
            Minecraft minecraft=Minecraft.getInstance();
            if(!ServerConfig.SHOW_STAT_SCREEN.get()) continue;
            if(minecraft.player == null || minecraft.screen != null || !ServerConfig.SPEC.isLoaded()) continue;
            minecraft.setScreen(new PlayerStatScreen());
        }
    }

    @SubscribeEvent
    public static void onLoggingOut(ClientPlayerNetworkEvent.LoggingOut loggingOut) {
        StatReloadListener.clearClient();
    }

    @SubscribeEvent
    public static void onMovementInputUpdate(MovementInputUpdateEvent movementInputUpdateEvent) {
        MobEffectInstance mobEffectInstance=movementInputUpdateEvent.getEntity().getEffect(ModEffects.PLAYFUL_ROOTS.get());
        if(mobEffectInstance == null) return;
        Input input=movementInputUpdateEvent.getInput();
        boolean[] value={input.up,input.down,input.right,input.left,input.jumping};
        int[] data={0,1,2,3,4};
        long values=31 * movementInputUpdateEvent.getEntity().getUUID().hashCode() + movementInputUpdateEvent.getEntity().tickCount + mobEffectInstance.getDuration();
        RandomSource randomSource=RandomSource.create(values);
        for(int index=data.length - 1;index > 0;index--) {
            int randomValue=randomSource.nextInt(index + 1);
            int randomValues=data[index];
            data[index]=data[randomValue];
            data[index]=randomValues;
        }
        boolean indexValue=true;
        for(int index=0;index < data.length;index++) {
            if(data[index] != index) {
                indexValue=false;
                break;
            }
        }
        if(indexValue) {
            data[0]=1;
            data[1]=0;
        }
        input.up=value[data[0]];
        input.down=value[data[1]];
        input.right=value[data[2]];
        input.left=value[data[3]];
        input.jumping=value[data[4]];
        input.forwardImpulse=(input.up ? 1.0f : 0.0f) - (input.down ? 1.0f : 0.0f);
        input.leftImpulse=(input.left ? 1.0f : 0.0f) - (input.right ? 1.0f : 0.0f);
    }
}
