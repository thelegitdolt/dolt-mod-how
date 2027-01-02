package com.dolthhaven.dolt_mod_how.core.registry;

import com.dolthhaven.dolt_mod_how.common.item.PoulpoItem;
import com.dolthhaven.dolt_mod_how.core.DoltModHow;
import com.teamabnormals.blueprint.core.util.item.CreativeModeTabContentsPopulator;
import com.teamabnormals.blueprint.core.util.registry.ItemSubRegistryHelper;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ShearsItem;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.registries.DeferredItem;

import static com.dolthhaven.dolt_mod_how.core.registry.DMHBlocks.WAX_BLOCK;
import static net.minecraft.world.item.crafting.Ingredient.of;

public class DMHItems {
    public static final ItemSubRegistryHelper ITEMS = DoltModHow.REGISTRY_HELPER.getItemSubHelper();

    public static final DeferredItem<Item> POULPO = ITEMS
            .createItem("poulpo", () -> new PoulpoItem(new Item.Properties()));

    public static final DeferredItem<Item> DIAMOND_SHEARS = ITEMS
            .createItem("diamond_shears", () -> new ShearsItem(new Item.Properties().durability(1541).component(DataComponents.TOOL, ShearsItem.createToolProperties())));

    public static void setUpTabEditors() {
        CreativeModeTabContentsPopulator.mod(DoltModHow.MOD_ID)
                .tab(CreativeModeTabs.BUILDING_BLOCKS)

                .tab(CreativeModeTabs.NATURAL_BLOCKS)
                .addItemsAfter(of(Blocks.HAY_BLOCK), WAX_BLOCK)
                .tab(CreativeModeTabs.TOOLS_AND_UTILITIES)
                .addItemsAfter(of(Items.SHEARS), DIAMOND_SHEARS);
    }
}
