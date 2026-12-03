package com.dolthhaven.dolt_mod_how.common.item;

import com.dolthhaven.dolt_mod_how.core.registry.DMHDataComponents;
import net.minecraft.core.GlobalPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;

public class RecoveryCompassItem {
    public static boolean isLocked(ItemStack stack) {
        assert stack.is(Items.RECOVERY_COMPASS);
        return stack.has(DMHDataComponents.DEATH_LOCATION.get());
    }

    @Nullable
    public static GlobalPos getLockedPosition(ItemStack stack) {
        assert stack.is(Items.RECOVERY_COMPASS);
        return stack.get(DMHDataComponents.DEATH_LOCATION.get());
    }

    private static void lock(GlobalPos pos, ItemStack stack) {
        assert stack.is(Items.RECOVERY_COMPASS);
        stack.set(DMHDataComponents.DEATH_LOCATION.get(), pos);
    }

    private static void unlock(ItemStack stack) {
        stack.remove(DMHDataComponents.DEATH_LOCATION.get());
    }

    public static InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        InteractionResultHolder<ItemStack> originalUse = Items.RECOVERY_COMPASS.use(level, player, hand);
        if (originalUse.getResult() != InteractionResult.PASS) return originalUse;

        ItemStack stack = player.getItemInHand(hand);
        if (isLocked(stack)) {
            unlock(stack);
            player.playSound(SoundEvents.GRINDSTONE_USE, 0.5F, 0.5F);
            return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
        } else if (player.getLastDeathLocation().isPresent()) {
            player.playSound(SoundEvents.LODESTONE_COMPASS_LOCK);
            boolean replaceItem = !player.getAbilities().instabuild && stack.getCount() == 1;

            if (replaceItem) {
                lock(player.getLastDeathLocation().get(), stack);
            } else {
                ItemStack newStack = new ItemStack(Items.RECOVERY_COMPASS);
                lock(player.getLastDeathLocation().get(), newStack);

                if (!player.getAbilities().instabuild) {
                    stack.shrink(1);
                }

                if (!player.getInventory().add(newStack)) {
                    player.drop(newStack, false);
                }
            }

            return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
        }

        return InteractionResultHolder.pass(stack);
    }
}
