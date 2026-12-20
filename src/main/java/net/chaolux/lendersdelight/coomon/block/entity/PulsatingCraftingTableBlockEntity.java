package net.chaolux.lendersdelight.coomon.block.entity;

import net.chaolux.lendersdelight.coomon.block.entity.container.PulsatingCraftingTableMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import javax.annotation.Nullable;


public class PulsatingCraftingTableBlockEntity extends BlockEntity implements Container, MenuProvider {
    private NonNullList<ItemStack> itemStackNonNullList=NonNullList.withSize(8,ItemStack.EMPTY);
    public PulsatingCraftingTableBlockEntity(BlockEntityType<?> blockEntityType, BlockPos blockPos, BlockState blockState) {
        super(blockEntityType,blockPos,blockState);
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int value, Inventory inventory, Player player) {
        return new PulsatingCraftingTableMenu(value,inventory,this,worldPosition);
    }

    @Override
    public int getContainerSize() {
        return 8;
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("container.lendersdelight.pulsating_crafting_table");
    }

    @Override
    public boolean isEmpty() {
        return itemStackNonNullList.stream().allMatch(ItemStack::isEmpty);
    }

    @Override
    public ItemStack getItem(int value) {
        return itemStackNonNullList.get(value);
    }

    @Override
    public ItemStack removeItem(int value,int data) {
        ItemStack itemStack= ContainerHelper.removeItem(itemStackNonNullList,value,data);
        if(!itemStack.isEmpty()) setChanged();
        return itemStack;
    }

    @Override
    public ItemStack removeItemNoUpdate(int value) {
        return ContainerHelper.takeItem(itemStackNonNullList,value);
    }

    @Override
    public void setItem(int value,ItemStack itemStack) {
        itemStackNonNullList.set(value,itemStack);
        if(itemStack.getCount() > getMaxStackSize()) itemStack.setCount(getMaxStackSize());
        setChanged();
    }

    @Override
    public boolean stillValid(Player player) {
        return level != null && level.getBlockEntity(worldPosition) == this && player.distanceToSqr(worldPosition.getX() + 0.5,worldPosition.getY() + 0.5,worldPosition.getZ() + 0.5) <= 64;
    }

    @Override
    public void clearContent() {
        itemStackNonNullList.clear();
        itemStackNonNullList=NonNullList.withSize(8,ItemStack.EMPTY);
        setChanged();
    }

    @Override
    protected void saveAdditional(CompoundTag compoundTag) {
        super.saveAdditional(compoundTag);
        ContainerHelper.saveAllItems(compoundTag,itemStackNonNullList);
    }

    @Override
    public void load(CompoundTag compoundTag) {
        super.load(compoundTag);
        itemStackNonNullList=NonNullList.withSize(8,ItemStack.EMPTY);
        ContainerHelper.loadAllItems(compoundTag,itemStackNonNullList);
    }
}
