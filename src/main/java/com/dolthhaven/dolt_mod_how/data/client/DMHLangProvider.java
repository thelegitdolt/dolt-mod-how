package com.dolthhaven.dolt_mod_how.data.client;

import com.dolthhaven.dolt_mod_how.core.DoltModHow;
import com.dolthhaven.dolt_mod_how.data.DMHAdvancements;
import net.neoforged.neoforge.common.data.LanguageProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;

public class DMHLangProvider extends LanguageProvider {
    public DMHLangProvider(GatherDataEvent event) {
        super(event.getGenerator().getPackOutput(), DoltModHow.MOD_ID, "en_us");
    }

    @Override
    protected void addTranslations() {
        advancement(DMHAdvancements.GENERATE_LOOT_WITH_BAD_LUCK, "Lucky Number 13", "Open a loot chest while afflicted with bad luck");
    }

    private void advancement(DMHAdvancements.AdvancementKey key, String title, String desc) {
        this.add("advancements.%s.%s.%s.title".formatted(DoltModHow.MOD_ID, key.category(), key.name()), title);
        this.add("advancements.%s.%s.%s.desc".formatted(DoltModHow.MOD_ID, key.category(), key.name()), desc);
    }
}
