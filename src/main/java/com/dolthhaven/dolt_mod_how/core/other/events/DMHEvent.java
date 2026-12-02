package com.dolthhaven.dolt_mod_how.core.other.events;

import com.dolthhaven.dolt_mod_how.core.DoltModHow;
import com.dolthhaven.dolt_mod_how.core.registry.DMHMobEffects;
import com.dolthhaven.dolt_mod_how.core.util.Consts;
import net.minecraft.core.component.DataComponents;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionBrewing;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;
import net.neoforged.neoforge.event.brewing.RegisterBrewingRecipesEvent;

@EventBusSubscriber(modid = DoltModHow.MOD_ID)
public class DMHEvent {
    private static final UniformInt COMMON_ORE = UniformInt.of(0, 2);
    private static final UniformInt RARE_ORE = UniformInt.of(1, 3);

    @SubscribeEvent
    public static void registerBrewing(RegisterBrewingRecipesEvent event) {
        PotionBrewing.Builder recipes = event.getBuilder();
        recipes.addStartMix(Consts.ZIRCONIA.itemOr(Items.SCULK), DMHMobEffects.NORMAL_MIMING);
        recipes.addMix(DMHMobEffects.NORMAL_MIMING, Items.FERMENTED_SPIDER_EYE, DMHMobEffects.NORMAL_GENEROSITY);
    }

    @SubscribeEvent
    public static void changeDiscStackSize(ModifyDefaultComponentsEvent event) {
        event.getAllItems().filter(item -> item.getDefaultInstance().has(DataComponents.JUKEBOX_PLAYABLE)).forEach(item -> {
            event.modify(item, builder -> builder.set(DataComponents.MAX_STACK_SIZE, 64));
        });
    }

//    @SubscribeEvent
//    public static void removePoisonIfPlayerKillsArthropodWithBOA(LivingDeathEvent event) {
//        Entity entity = event.getEntity();
//
//        if (entity.level() instanceof ServerLevel SL && event.getSource().getEntity() instanceof LivingEntity attacker) {
//
//            boolean shouldRemovePoison = attacker.hasEffect(MobEffects.POISON)
//                    && attacker.getItemInHand(MAIN_HAND).getAllEnchantments().containsKey(Enchantments.BANE_OF_ARTHROPODS)
//                    && event.getEntity().getType().is(EntityTypeTags.ARTHROPOD);
//
//            if (shouldRemovePoison) {
//                attacker.removeEffect(MobEffects.POISON);
//                for (int i = 0; i < 7; i++) {
//                    SL.sendParticles(DMHParticles.POISON_HEART.get(), attacker.getRandomX(0.5f), attacker.getRandomY(), attacker.getRandomZ(0.5), 1,
//                            0, 0, 0, 0);
//                    ;
//                }
//                SL.playSound(attacker, attacker.getOnPos(), SoundEvents.ALLAY_ITEM_TAKEN, SoundSource.PLAYERS, 1.0f, 1.0f);
//            }
//        }
//    }
//
//    @SubscribeEvent
//    public static void onPlayerBreakOreEvent(BlockEvent.BreakEvent event) {
//        if (event.getPlayer() instanceof ServerPlayer serverPlayer && !(event.getState().getBlock() instanceof BeehiveBlock)) {
//            CriteriaTriggers.BEE_NEST_DESTROYED.trigger(serverPlayer, event.getState(), serverPlayer.getItemInHand(MAIN_HAND), 0);
//        }
//
//        if (!DMHConfig.COMMON.doMetalOresDropXP.get()) {
//            return;
//        }
//
//        if (event.getLevel() instanceof ServerLevel level) {
//            BlockState state = event.getState();
//
//            if (!event.getPlayer().hasCorrectToolForDrops(state) ||
//                    EnchantmentHelper.getEnchantmentLevel(Enchantments.SILK_TOUCH, event.getPlayer()) > 0) {
//                return;
//            }
//
//            if (event.() == 0) {
//                if (state.is(DMHTags.COMMON_ORES)) {
//                    int exp = COMMON_ORE.sample(level.getRandom());
//                } else if (state.is(DMHTags.RARE_ORES)) {
//                    event.setExpToDrop(RARE_ORE.sample(level.getRandom()));
//                }
//            }
//        }
//    }
//
//
//    @SubscribeEvent
//    public static void onPlayerBreakCropsEvent(BlockEvent.BreakEvent event) {
//        if (!DMHConfig.COMMON.doCropBlocksDropXP.get()) {
//            return;
//        }
//
//        if (event.getLevel() instanceof ServerLevel level) {
//            BlockState state = event.getState();
//            if (state.getBlock() instanceof CropBlock cropBlock &&
//                    !state.is(DMHTags.NO_XP_CROPS) &&
//                    cropBlock.isMaxAge(state)) {
//
//                UniformInt crop_sampler = UniformInt.of(
//                        DMHConfig.COMMON.minCropXpDrops.get(),
//                        DMHConfig.COMMON.maxCropXpDrops.get());
//
//                event.setExpToDrop(crop_sampler.sample(level.getRandom()));
//            }
//        }
//    }
//
//    @SubscribeEvent
//    public static void doStuff(PlayerInteractEvent.RightClickItem event) {
//        Item self = event.getItemStack().getItem();
//        if (self == Items.RECOVERY_COMPASS && event.getEntity().isShiftKeyDown()) {
//            InteractionResultHolder<ItemStack> newResult = RecoveryCompassItem.use(event.getLevel(), event.getEntity(), event.getHand());
//            if (newResult.getResult().consumesAction()) {
//                event.setCancellationResult(newResult.getResult());
//                event.setCanceled(true);
//            }
//        }
//    }
//
//    @SubscribeEvent
//    public static void entitySpawnEvent(MobSpawnEvent.FinalizeSpawn event) {
////        if (ModList.get().isLoaded(DMHUtils.Constants.FTGU) && DMHConfig.COMMON.doltChargedCreeperTweaks.get()) {
////            if (event.getSpawnType() == MobSpawnType.NATURAL &&
////                    !DMHFTGUCompat.shouldSpawnChargedCreeper(event.getLevel().getLevel(), event.getEntity().blockPosition(), event.getEntity())) {
////                event.setSpawnCancelled(true);
////                event.setResult(Event.Result.DENY);
////            }
////        }
//    }
//
//    @SubscribeEvent
//    public static void doomedEffectEvent(MobEffectEvent.Applicable event) {
////        if (ModList.get().isLoaded(DMHUtils.Constants.FTGU)) {
////            if (DMHConfig.COMMON.doltChargedCreeperTweaks.get() && DMHFTGUCompat.isDoomedEffect(event.getEffectInstance())) {
////                event.setResult(Event.Result.DENY);
////            }
////        }
//    }
}