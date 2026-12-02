package com.dolthhaven.dolt_mod_how.core.other;

import com.dolthhaven.dolt_mod_how.core.DMHConfig;


public class DoltModHowDataUtil {
    public static void registerData() {
        if (DMHConfig.COMMON.noMoreAwkwardPotions.get()) {
            try {
                changeAwkwardPotionsToWater();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void changeAwkwardPotionsToWater() {
//        PotionBrewing.POTION_MIXES.removeIf(mix -> mix.to.get() == Potions.MUNDANE);
//        DataUtil.addMix(Potions.WATER, Items.POISONOUS_POTATO, Potions.MUNDANE);
//
//
//        for (ListIterator<PotionBrewing.Mix<Potion>> mixer = PotionBrewing.POTION_MIXES.listIterator(); mixer.hasNext();) {
//            PotionBrewing.Mix<Potion> mix = mixer.next();
//            if (mix.from.get() == Potions.AWKWARD) {
//                mixer.remove();
//                mixer.add(new PotionBrewing.Mix<>(ForgeRegistries.POTIONS, Potions.WATER, mix.ingredient, mix.to.get()));
//            }
//        }
    }
}
