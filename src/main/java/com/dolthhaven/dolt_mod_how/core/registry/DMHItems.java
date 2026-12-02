package com.dolthhaven.dolt_mod_how.core.registry;

import com.dolthhaven.dolt_mod_how.common.item.PoulpoItem;
import com.dolthhaven.dolt_mod_how.core.DoltModHow;
import com.teamabnormals.blueprint.core.util.item.CreativeModeTabContentsPopulator;
import com.teamabnormals.blueprint.core.util.registry.BlockSubRegistryHelper;
import com.teamabnormals.blueprint.core.util.registry.ItemSubRegistryHelper;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.registries.DeferredItem;

import java.util.function.Predicate;
import java.util.function.Supplier;

import static com.dolthhaven.dolt_mod_how.core.registry.DMHBlocks.ALPHACENE_PATH;
import static com.dolthhaven.dolt_mod_how.core.registry.DMHBlocks.WAX_BLOCK;
import static net.minecraft.world.item.crafting.Ingredient.of;

public class DMHItems {
    public static final ItemSubRegistryHelper ITEMS = DoltModHow.REGISTRY_HELPER.getItemSubHelper();

    public static final DeferredItem<Item> POULPO = ITEMS
            .createItem("poulpo", () -> new PoulpoItem(new Item.Properties()));

    
//    public static final DeferredItem<Item> ALPHACENE_SALAD = HELPER.createItem("alphacene_salad",
//            () -> new ConsumableItem(new Item.Properties().food(Food.ALPHACENE_SALAD).craftRemainder(Items.BOWL).stacksTo(16), true));

    public static void setUpTabEditors() {
        var thing = CreativeModeTabContentsPopulator.mod(DoltModHow.MOD_ID)
                .tab(CreativeModeTabs.BUILDING_BLOCKS)

                .tab(CreativeModeTabs.NATURAL_BLOCKS)
                .addItemsAfter(of(Blocks.HAY_BLOCK), WAX_BLOCK)
                .addItemsAfter(of(Items.DIRT_PATH), ALPHACENE_PATH);
    }

    public static Predicate<ItemStack> ofLoaded(Supplier<Item> item, String... modids) {
        return stack -> (BlockSubRegistryHelper.areModsLoaded(modids) && of(item.get()).test(stack));
    }

    public static class Food {
//        public static final FoodProperties ALPHACENE_SALAD = (new FoodProperties.Builder()).alwaysEat().nutrition(6).saturationMod(0.6F)
//                .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 100, 0), 1.0F).build();
    }
}
