package com.dolthhaven.dolt_mod_how.data;

import com.dolthhaven.dolt_mod_how.core.DoltModHow;
import com.dolthhaven.dolt_mod_how.core.registry.DMHItems;
import com.teamabnormals.blueprint.core.data.server.BlueprintRecipeProvider;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import org.jetbrains.annotations.NotNull;

import static com.dolthhaven.dolt_mod_how.core.registry.DMHBlocks.WAX_BLOCK;

public class DMHRecipes extends BlueprintRecipeProvider {
    public DMHRecipes(GatherDataEvent event) {
        super(DoltModHow.MOD_ID, event.getGenerator().getPackOutput(), event.getLookupProvider());
    }


    @Override
    public void buildRecipes(@NotNull RecipeOutput output) {
        this.storageRecipes(output, RecipeCategory.MISC, Items.HONEYCOMB, RecipeCategory.BUILDING_BLOCKS, WAX_BLOCK.get());
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, DMHItems.DIAMOND_SHEARS)
                .pattern(" d")
                .pattern("d ")
                .define('d', Items.DIAMOND)
                .unlockedBy("has_diamond", has(Items.DIAMOND)).save(output);
    }
}
