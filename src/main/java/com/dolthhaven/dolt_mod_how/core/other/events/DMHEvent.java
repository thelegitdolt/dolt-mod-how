package com.dolthhaven.dolt_mod_how.core.other.events;

import com.dolthhaven.dolt_mod_how.core.DMHConfig;
import com.dolthhaven.dolt_mod_how.core.DoltModHow;
import com.dolthhaven.dolt_mod_how.core.registry.DMHMobEffects;
import com.dolthhaven.dolt_mod_how.core.util.Consts;
import com.dolthhaven.dolt_mod_how.data.tag.DMHDatamaps;
import com.dolthhaven.dolt_mod_how.data.tag.DMHTags;
import com.google.common.base.Suppliers;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionBrewing;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.common.ItemAbility;
import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;
import net.neoforged.neoforge.event.brewing.RegisterBrewingRecipesEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.level.BlockDropsEvent;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.neoforge.registries.datamaps.DataMapType;

import java.util.ListIterator;
import java.util.function.Supplier;

import static net.minecraft.world.InteractionHand.MAIN_HAND;

@EventBusSubscriber(modid = DoltModHow.MOD_ID)
public class DMHEvent {
    private static final UniformInt COMMON_ORE = UniformInt.of(0, 2);
    private static final UniformInt RARE_ORE = UniformInt.of(1, 3);

    private static final Supplier<UniformInt> CROP_XP = Suppliers.memoize(() ->
            UniformInt.of(DMHConfig.COMMON.minCropXpDrops.get(), DMHConfig.COMMON.maxCropXpDrops.get()));

    @SubscribeEvent
    public static void registerBrewing(RegisterBrewingRecipesEvent event) {
        PotionBrewing.Builder recipes = event.getBuilder();
        recipes.addStartMix(Consts.ZIRCONIA.itemOr(Items.SCULK), DMHMobEffects.NORMAL_MIMING);
        recipes.addMix(DMHMobEffects.NORMAL_MIMING, Items.FERMENTED_SPIDER_EYE, DMHMobEffects.NORMAL_GENEROSITY);
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void changeBrewing(RegisterBrewingRecipesEvent event) {
        if (!DMHConfig.COMMON.noMoreAwkwardPotions.get()) return;

        PotionBrewing.Builder recipes = event.getBuilder();
        ListIterator<PotionBrewing.Mix<Potion>> iterator = recipes.potionMixes.listIterator();
        while (iterator.hasNext()) {
            PotionBrewing.Mix<Potion> mix = iterator.next();
            boolean isWaterToMundaneRecipe = is(mix.from(), Consts.WATER_POTION) && is(mix.to(), Consts.MUNDANE_POTION);
            boolean isWaterToAwkwardRecipe = is(mix.from(), Consts.WATER_POTION) && is(mix.to(), Consts.AWKWARD);
            if (isWaterToAwkwardRecipe || isWaterToMundaneRecipe) {
                iterator.remove();
            } else if (is(mix.from(), Consts.AWKWARD)) {
                PotionBrewing.Mix<Potion> potion = new PotionBrewing.Mix<>(Potions.WATER, mix.ingredient(), mix.to());
                iterator.remove();
                iterator.add(potion);
            }
        }
        recipes.addMix(Potions.WATER, Items.POISONOUS_POTATO, Potions.MUNDANE);
    }

    private static boolean is(Holder<Potion> potionHolder, Consts.ModResource loc) {
        return potionHolder.getKey().location().equals(loc.loc());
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
    @SubscribeEvent
    public static void onPlayerBreakOreEvent(BlockDropsEvent event) {
        if (DMHConfig.COMMON.doMetalOresDropXP.get() && event.getLevel() instanceof ServerLevel level && event.getBreaker() instanceof Player player) {
            BlockState state = event.getState();
            ItemStack stack = player.getItemInHand(MAIN_HAND);
            boolean correctTool = stack.isCorrectToolForDrops(state);

            if (correctTool) {
                int exp = 0;
                if (state.is(DMHTags.COMMON_ORES)) {
                    exp = COMMON_ORE.sample(level.getRandom());
                } else if (state.is(DMHTags.RARE_ORES)) {
                    exp = RARE_ORE.sample(level.getRandom());
                }
                // remove xp when silk touch is used
                exp = EnchantmentHelper.processBlockExperience(level, stack, exp);
                event.setDroppedExperience(exp);
            }
        }
    }

    @SubscribeEvent
    public static void hoeUntillEvent(BlockEvent.BlockToolModificationEvent event) {
        if (event.getItemAbility() == ItemAbilities.HOE_TILL && DMHConfig.COMMON.doUntillableFarmland.get()) {
            Consts.ModResource resource = event.getState().getBlockHolder().getData(DMHDatamaps.HOE_UNTILL_MAP);
            if (resource == null || !resource.exists()) return;
            event.setFinalState(resource.block().defaultBlockState());
        }
    }

    @SubscribeEvent
    public static void onPlayerBreakCropsEvent(BlockDropsEvent event) {
        if (DMHConfig.COMMON.doCropBlocksDropXP.get() && event.getLevel() instanceof ServerLevel level) {
            BlockState state = event.getState();
            boolean brokeMatureCrop = state.getBlock() instanceof CropBlock cropBlock && !state.is(DMHTags.NO_XP_CROPS) && cropBlock.isMaxAge(state);
            if (brokeMatureCrop) {
                event.setDroppedExperience(CROP_XP.get().sample(level.getRandom()));
            }
        }
    }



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