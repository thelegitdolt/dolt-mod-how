package com.dolthhaven.dolt_mod_how.core.mixin.vanilla;

import com.dolthhaven.dolt_mod_how.core.DMHConfig;
import com.dolthhaven.dolt_mod_how.core.DoltModHow;
import com.dolthhaven.dolt_mod_how.core.util.RegUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.JukeboxBlock;
import net.minecraft.world.level.block.LightningRodBlock;
import net.minecraft.world.level.block.entity.JukeboxBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Optional;

/**
 * Mixins lightning bolts so that when they strike a jukebox filled with a disc, the disc is set to epilogue.
 */
@Mixin(LightningBolt.class)
public abstract class LightningBoltMixin extends Entity {
    @Shadow protected abstract BlockPos getStrikePosition();

    public LightningBoltMixin(EntityType<?> p_19870_, Level p_19871_) {
        super(p_19870_, p_19871_);
    }

    @Inject(method = "tick()V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LightningBolt;clearCopperOnLightningStrike(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;)V"))
    private void DoltModHow$StruckJukeboxPlaysEpilogue(CallbackInfo ci) {
        if (!DMHConfig.COMMON.discToSpawnAfterJukeboxStruckWithLightning.get().equals("no"))
            tryDoJukebox(this.level(), this.getStrikePosition());
    }

    @Unique
    private static void logError() {
        DoltModHow.LOGGER.error("INVALID DISC DETECTED. IN THE DOLT MOD HOW CONFIG vanilla/disc/Lightning Disc FIELD.");
        DoltModHow.LOGGER.error("THAT'S EITHER NOT A DISC ITEM, OR AN INCORRECT RESOURCE LOCATION. YOU SUCK. LEARN TO TYPE IDIOT.");
        DoltModHow.LOGGER.error("Or, if it is a disc item, report to " + DoltModHow.GIT_URL + " and I'm sorry I called you an idiot.");
    }

    @Unique
    private static ItemStack tryGetDisc() {
        Optional<ItemStack> discLoc = Optional.ofNullable(ResourceLocation.tryParse(DMHConfig.COMMON.discToSpawnAfterJukeboxStruckWithLightning.get()))
                .map(RegUtil::item)
                .map(ItemStack::new)
                .map(stack -> stack.has(DataComponents.JUKEBOX_PLAYABLE) ? stack : null);
        discLoc.ifPresentOrElse(stack -> {}, LightningBoltMixin::logError);
        return discLoc.orElse(null);
    }

    @Unique
    private static void tryDoJukebox(Level level, BlockPos struckPos)  {
        if (struckPos.getY() > 1)
            return;

        ItemStack discStack = tryGetDisc();
        if (discStack == null)
            return;

        BlockPos pos = (level.getBlockState(struckPos).getBlock() instanceof LightningRodBlock) ?
                struckPos.relative(level.getBlockState(struckPos).getValue(LightningRodBlock.FACING).getOpposite()) :
                struckPos;

        BlockState state = level.getBlockState(pos);

        if (level.getBlockEntity(pos) instanceof JukeboxBlockEntity jukeEntity) {
            ItemStack stack = jukeEntity.getItem(0);
            if (state.getValue(JukeboxBlock.HAS_RECORD) && !ItemStack.isSameItem(stack, discStack)) {
                jukeEntity.setItem(0, discStack);
            }
        }
    }
}