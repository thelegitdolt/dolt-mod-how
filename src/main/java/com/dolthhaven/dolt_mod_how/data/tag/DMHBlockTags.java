package com.dolthhaven.dolt_mod_how.data.tag;

import com.dolthhaven.dolt_mod_how.core.DoltModHow;
import com.dolthhaven.dolt_mod_how.core.util.DMHUtils;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import org.jetbrains.annotations.NotNull;

import static com.dolthhaven.dolt_mod_how.core.registry.DMHBlocks.ALPHACENE_PATH;
import static com.dolthhaven.dolt_mod_how.core.registry.DMHBlocks.WAX_BLOCK;
import static net.minecraft.world.level.block.Blocks.*;

public class DMHBlockTags extends BlockTagsProvider {
    public DMHBlockTags(GatherDataEvent event) {
        super(event.getGenerator().getPackOutput(), event.getLookupProvider(), DoltModHow.MOD_ID, event.getExistingFileHelper());
    }

    @Override
    public void addTags(HolderLookup.@NotNull Provider provider) {
        this.tag(BlockTags.MINEABLE_WITH_SHOVEL).add(ALPHACENE_PATH.get());


        this.tag(DMHTags.NO_XP_CROPS)
                .addOptional(ResourceLocation.fromNamespaceAndPath(DMHUtils.Constants.FARMERS_DELIGHT, "tomatoes"));

        // todo: add to lowdoltenuine
//        this.tag(ModTags.MINEABLE_WITH_KNIFE)
//                .addOptional(JNEBlocks.SORROWSQUASH.getId()).addOptional(JNEBlocks.CARVED_SORROWSQUASH.getId())
//                .addOptional(DMHUtils.Constants.DINOSAUR_CHOP)
//                .addOptional(DMHUtils.Constants.COOKED_DINOSAUR_CHOPS);
        this.tag(DMHTags.MINEABLE_SHEARS).add(HONEYCOMB_BLOCK, WAX_BLOCK.get());

        this.tag(DMHTags.RARE_ORES).addTags(BlockTags.GOLD_ORES)
                .addOptionalTag(ResourceLocation.fromNamespaceAndPath("forge", "ores/silver"))
                .addOptionalTag(ResourceLocation.fromNamespaceAndPath("forge", "ores/tin"))
                .addOptionalTag(ResourceLocation.fromNamespaceAndPath("forge", "ores/palladium"));
        this.tag(DMHTags.COMMON_ORES).add(AMETHYST_CLUSTER).addTags(BlockTags.IRON_ORES, BlockTags.COPPER_ORES)
                .addOptional(ResourceLocation.fromNamespaceAndPath("pigsteel", "porkslag"))
                .addOptionalTag(ResourceLocation.fromNamespaceAndPath("forge", "ores/lead"))
                .addOptionalTag(ResourceLocation.fromNamespaceAndPath("forge", "ores/zinc"));

        this.tag(DMHTags.CHANNELS_LIGHTNING).add(JUKEBOX);
    }

}
