package com.dolthhaven.dolt_mod_how.data.client;

import com.dolthhaven.dolt_mod_how.core.DoltModHow;
import com.dolthhaven.dolt_mod_how.core.registry.DMHMobEffects;
import com.dolthhaven.dolt_mod_how.core.util.RegUtil;
import com.dolthhaven.dolt_mod_how.data.DMHAdvancements;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.alchemy.Potion;
import net.neoforged.neoforge.common.data.LanguageProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.function.Supplier;

import static com.dolthhaven.dolt_mod_how.core.registry.DMHBlocks.WAX_BLOCK;
import static com.dolthhaven.dolt_mod_how.core.registry.DMHItems.DIAMOND_SHEARS;
import static com.dolthhaven.dolt_mod_how.core.registry.DMHItems.POULPO;

public class DMHLangProvider extends LanguageProvider {
    public DMHLangProvider(GatherDataEvent event) {
        super(event.getGenerator().getPackOutput(), DoltModHow.MOD_ID, "en_us");
    }

    @Override
    protected void addTranslations() {
        addItem(POULPO, "Poulpo");
        addItem(DIAMOND_SHEARS, "Diamond Shears");
        addBlock(WAX_BLOCK, "Wax Block");
        potion(DMHMobEffects.GENEROSITY, "Generosity");
        potion(DMHMobEffects.MIMING, "Miming");

        subtitle(POULPO, "poulpoes", "Revengeance_Mode_Select.wav.ogg");


        advancement(DMHAdvancements.GENERATE_LOOT_WITH_BAD_LUCK, "Lucky Number 13", "Open a loot chest while afflicted with bad luck");
    }

    private void subtitle(Supplier<Item> item, String action, String translation) {
        String id = RegUtil.itemId(item.get()).getPath();
        this.add("subtitles.dolt_mod_how.item.%s.%s".formatted(id, action), translation);
    }

    private void advancement(DMHAdvancements.AdvancementKey key, String title, String desc) {
        this.add("advancements.%s.%s.%s.title".formatted(DoltModHow.MOD_ID, key.category(), key.name()), title);
        this.add("advancements.%s.%s.%s.desc".formatted(DoltModHow.MOD_ID, key.category(), key.name()), desc);
    }

    private void potion(Supplier<MobEffect> effect, String name) {
        this.addEffect(effect, name);
        String effectId = BuiltInRegistries.MOB_EFFECT.getKey(effect.get()).getPath();
        this.add("item.minecraft.lingering_potion.effect.%s".formatted(effectId), "Lingering Potion of %s".formatted(name));
        this.add("item.minecraft.splash_potion.effect.%s".formatted(effectId), "Splash Potion of %s".formatted(name));
        this.add("item.minecraft.potion.effect.%s".formatted(effectId), "Potion of %s".formatted(name));
        this.add("item.minecraft.tipped_arrow.effect.%s".formatted(effectId), "Arrow of %s".formatted(name));
    }
}
