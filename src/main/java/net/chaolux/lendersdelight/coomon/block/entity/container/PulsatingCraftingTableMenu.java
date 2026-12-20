package net.chaolux.lendersdelight.coomon.block.entity.container;

import net.chaolux.lendersdelight.coomon.crafting.PulsatingCraftingTableRecipe;
import net.chaolux.lendersdelight.registry.block.ModBlocks;
import net.chaolux.lendersdelight.registry.crafting.ModRecipeTypes;
import net.chaolux.lendersdelight.registry.menu.ModMenuTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;


public class PulsatingCraftingTableMenu extends AbstractContainerMenu {
    private Container container;
    private ResultContainer resultContainer=new ResultContainer();
    private ContainerLevelAccess containerLevelAccess;
    private Level level;
    private PulsatingCraftingTableRecipe pulsatingCraftingTableRecipe;
    public PulsatingCraftingTableMenu(int value, Inventory inventory, FriendlyByteBuf friendlyByteBuf) {
        this(value,inventory,new SimpleContainer(8),friendlyByteBuf.readBlockPos());
    }

    public PulsatingCraftingTableMenu(int value, Inventory inventory, Container container, BlockPos blockPos) {
        super(ModMenuTypes.PULSATING_CRAFTING_TABLE_MENU.get(),value);
        checkContainerSize(container,8);
        this.container=container;
        this.level=inventory.player.level();
        this.containerLevelAccess=ContainerLevelAccess.create(level,blockPos);
        int data=0;
        for (int index=0;index < 3;index++) {
            for (int indexValue=0;indexValue < 3;indexValue++) {
                if(index == 1 && indexValue == 1) continue;
                addSlot(new Slot(container,data++,30 + indexValue * 18,17 + index * 18));
            }
        }
        addSlot(new Slot(resultContainer,0,124,35) {
            @Override
            public boolean mayPlace(ItemStack itemStack) {
                return false;
            }

            @Override
            public boolean mayPickup(Player player) {
                return isCraft();
            }

            @Override
            public void onTake(Player player,ItemStack itemStack) {
                super.onTake(player,itemStack);
                get(player);
            }
        });
        for(int index=0;index < 3;index++) {
            for (int indexValue=0;indexValue < 9;indexValue++) {
                addSlot(new Slot(inventory,9 + index * 9 + indexValue,8 + indexValue * 18,84 + index * 18));
            }
        }
        for (int index=0;index < 9;index++) {
            addSlot(new Slot(inventory,index,8 + index * 18,142));
        }
        update();
    }

    private boolean isCraft() {
        if(level.isClientSide) return !resultContainer.getItem(0).isEmpty();
        return pulsatingCraftingTableRecipe != null && pulsatingCraftingTableRecipe.matches(container,level);
    }

    private void update() {
        if(level.isClientSide) return;
        pulsatingCraftingTableRecipe=level.getRecipeManager().getRecipeFor(ModRecipeTypes.PULSATING_TYPE.get(),container,level).orElse(null);
        resultContainer.setItem(0,pulsatingCraftingTableRecipe != null ? pulsatingCraftingTableRecipe.assemble(container,level.registryAccess()) : ItemStack.EMPTY);
    }

    private void get(Player player) {
        if(level.isClientSide || !isCraft()) return;
        for(int index=0;index < container.getContainerSize();index++) {
            ItemStack itemStack=container.getItem(index);
            if(itemStack.isEmpty()) continue;
            ItemStack stack=itemStack.getCraftingRemainingItem();
            container.removeItem(index,1);
            if(!stack.isEmpty()) {
                if(container.getItem(index).isEmpty()) {
                    container.setItem(index,stack);
                } else if(!player.getInventory().add(stack)) {
                    player.drop(stack,false);
                }
            }
        }
        container.setChanged();
        update();
    }

    @Override
    public void broadcastChanges() {
        update();
        super.broadcastChanges();
    }

    @Override
    public void clicked(int value, int data, ClickType clickType,Player player) {
        if(!level.isClientSide && !stillValid(player)) return;
        update();
        super.clicked(value,data,clickType,player);
    }

    @Override
    public boolean stillValid(Player player) {
        return container.stillValid(player) && stillValid(containerLevelAccess,player, ModBlocks.PULSATING_CRAFTING_TABLE.get());
    }

    @Override
    public boolean canTakeItemForPickAll(ItemStack itemStack,Slot slot) {
        return slot.container != resultContainer && super.canTakeItemForPickAll(itemStack,slot);
    }

    private boolean inventory(ItemStack itemStack) {
        int value=itemStack.getCount();
        for(int index=9;index < 45;index++) {
            Slot slot=slots.get(index);
            ItemStack stack=slot.getItem();
            if(!slot.mayPlace(itemStack)) continue;
            if(stack.isEmpty()) {
                value -= slot.getMaxStackSize(itemStack);
            } else if(ItemStack.isSameItemSameTags(stack,itemStack)) {
                value -= Math.max(0,slot.getMaxStackSize(itemStack) - stack.getCount());
            }
            if(value <= 0) return true;
        }
        return false;
    }

    @Override
    public ItemStack quickMoveStack(Player player,int value) {
        Slot slot=slots.get(value);
        if(!slot.hasItem()) return ItemStack.EMPTY;
        ItemStack itemStack=slot.getItem();
        ItemStack stack=itemStack.copy();
        if(value == 8) {
            if(!isCraft() || !inventory(itemStack)) return ItemStack.EMPTY;
            if(!moveItemStackTo(itemStack,9,45,true)) return ItemStack.EMPTY;
            slot.onQuickCraft(itemStack,stack);
            slot.onTake(player,stack);
            return stack;
        } else if(value < 8) {
            if(!moveItemStackTo(itemStack,9,45,false)) return ItemStack.EMPTY;
        } else {
            if(!moveItemStackTo(itemStack,0,8,false)) {
                if(value < 36) {
                    if(!moveItemStackTo(itemStack,36,45,false)) return ItemStack.EMPTY;
                } else {
                    if(!moveItemStackTo(itemStack,9,36,false)) return ItemStack.EMPTY;
                }
            }
        }
        if(itemStack.isEmpty()) {
            slot.set(ItemStack.EMPTY);
        } else {
            slot.setChanged();
        }
        if(itemStack.getCount() == stack.getCount()) return ItemStack.EMPTY;
        slot.onTake(player,itemStack);
        return stack;
    }
}
