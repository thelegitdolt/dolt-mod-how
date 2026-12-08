package com.dolthhaven.dolt_mod_how.data;

import com.dolthhaven.dolt_mod_how.core.DoltModHow;
import com.dolthhaven.dolt_mod_how.core.registry.DMHCriteriaTriggers;
import com.dolthhaven.dolt_mod_how.core.util.Consts;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementRewards;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.critereon.*;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.AnyOfCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemEntityPropertyCondition;
import net.neoforged.neoforge.common.data.AdvancementProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class DMHAdvancements implements AdvancementProvider.AdvancementGenerator {
    public static AdvancementProvider create(GatherDataEvent event, CompletableFuture<HolderLookup.Provider> lookup) {
        return new AdvancementProvider(event.getGenerator().getPackOutput(), lookup, event.getExistingFileHelper(), List.of(new DMHAdvancements()));
    }

    public static final AdvancementKey GENERATE_LOOT_WITH_BAD_LUCK = new AdvancementKey("adventure", "generate_loot_with_bad_luck");

    @Override
    public void generate(HolderLookup.Provider provider, Consumer<AdvancementHolder> consumer, ExistingFileHelper existingFileHelper) {
        GENERATE_LOOT_WITH_BAD_LUCK.goalAdvancement(Consts.MINECRAFT.rl("adventure/root"), () -> Items.CHEST)
                .addCriterion("do_bad_luck", DMHCriteriaTriggers.GENERATE_LOOT_WITH_BAD_LUCK.get().createCriterion(
                        new PlayerTrigger.TriggerInstance(Optional.empty()))).save(consumer, adventure("generate_loot_with_bad_luck"));
    }

    private static String adventure(String name) {
        return DoltModHow.rl("adventure/" + name).toString();
    }

    private static String other(String name) {
        return DoltModHow.rl("other/" + name).toString();
    }

    private static String husbandry(String name) {
        return DoltModHow.rl("husbandry/" + name).toString();
    }

    private static String nether(String name) {
        return DoltModHow.rl("nether/" + name).toString();
    }

    private static LootItemCondition entityHasCond(EntityPredicate.Builder predicate) {
        return LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.THIS, predicate).build();
    }

    private static Advancement.Builder challenge(String name, String category, ResourceLocation parent, Supplier<Item> icon) {
        return createAdvancement(name, category, parent, icon, AdvancementType.CHALLENGE, true, true, false, 100);
    }

    private static Advancement.Builder createAdvancement(String name, String category, ResourceLocation parent, Supplier<Item> icon, AdvancementType frame, boolean showToast, boolean announceToChat, boolean hidden, int xpLevel) {
        AdvancementRewards rewards = xpLevel != 0 ? AdvancementRewards.Builder.experience(xpLevel).build() : AdvancementRewards.EMPTY;
        return Advancement.Builder.advancement().parent(Advancement.Builder.advancement().build(parent)).display(icon.get(),
                DoltModHow.translatable("advancements.%s." + category + "." + name + ".title"),
                DoltModHow.translatable("advancements.%s." + category + "." + name + ".description"),
                null, frame, showToast, announceToChat, hidden).rewards(rewards);
    }

    private static Optional<ContextAwarePredicate> pred(LootItemCondition... conditions) {
        return Optional.of(ContextAwarePredicate.create(conditions));
    }

    private static LootItemCondition reqHoldingItem(Item item) {
        return new AnyOfCondition.Builder(
                LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.THIS,
                        EntityPredicate.Builder.entity().equipment(
                                        new EntityEquipmentPredicate.Builder().mainhand(ItemPredicate.Builder.item().of(item)))
                                .build()),
                LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.THIS,
                        EntityPredicate.Builder.entity().equipment(
                                        new EntityEquipmentPredicate.Builder().offhand(ItemPredicate.Builder.item().of(item)))
                                .build())
        ).build();
    }

    public record AdvancementKey(String category, String name) {
        public Advancement.Builder goalAdvancement(ResourceLocation parent, Supplier<Item> icon) {
            return createAdvancement(name, category, parent, icon, AdvancementType.TASK, true, true, false, 0);
        }
    }
}
