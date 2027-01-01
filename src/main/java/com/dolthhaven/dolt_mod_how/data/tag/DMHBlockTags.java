package com.dolthhaven.dolt_mod_how.data.tag;

import com.dolthhaven.dolt_mod_how.core.DoltModHow;
import com.dolthhaven.dolt_mod_how.core.util.Consts;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import org.jetbrains.annotations.NotNull;

import static com.dolthhaven.dolt_mod_how.core.registry.DMHBlocks.WAX_BLOCK;
import static net.minecraft.world.level.block.Blocks.*;

public class DMHBlockTags extends BlockTagsProvider {
    public DMHBlockTags(GatherDataEvent event) {
        super(event.getGenerator().getPackOutput(), event.getLookupProvider(), DoltModHow.MOD_ID, event.getExistingFileHelper());
    }

    @Override
    public void addTags(HolderLookup.@NotNull Provider provider) {
        this.tag(DMHTags.NO_XP_CROPS)
                .addOptional(Consts.FARMERS_DELIGHT.rl("tomatoes"));

        // todo: add to lowdoltenuine
//        this.tag(ModTags.MINEABLE_WITH_KNIFE)
//                .addOptional(JNEBlocks.SORROWSQUASH.getId()).addOptional(JNEBlocks.CARVED_SORROWSQUASH.getId())
//                .addOptional(DMHUtils.Constants.DINOSAUR_CHOP)
//                .addOptional(DMHUtils.Constants.COOKED_DINOSAUR_CHOPS);
        this.tag(DMHTags.MINEABLE_SHEARS).add(HONEYCOMB_BLOCK, WAX_BLOCK.get());

        this.tag(DMHTags.REPLACEABLE).add(PINK_PETALS, MOSS_CARPET)
                .addOptional(Consts.CHEERY_WILDFLOWERS.loc()).addOptional(Consts.HOPEFUL_WILDFLOWERS.loc()).addOptional(Consts.MOODY_WILDFLOWERS.loc())
                .addOptional(Consts.ALPHACENE_MOSS_CARPET.loc()).addOptional(Consts.DRY_MOSS_CARPET.loc()).addOptional(Consts.FALLEN_LEAVES.loc())
                .addOptional(Consts.RED_ALGAE_CARPET.loc());

        this.tag(DMHTags.TOOL_OPTIONAL_FOR_BREAKING).add(STONE);

        this.tag(DMHTags.RARE_ORES).addTags(BlockTags.GOLD_ORES)
                .addOptionalTag(ResourceLocation.fromNamespaceAndPath("c", "ores/silver"))
                .addOptionalTag(ResourceLocation.fromNamespaceAndPath("c", "ores/tin"))
                .addOptionalTag(ResourceLocation.fromNamespaceAndPath("c", "ores/tungsten"))
                .addOptionalTag(ResourceLocation.fromNamespaceAndPath("c", "ores/palladium"));
        this.tag(DMHTags.COMMON_ORES).add(AMETHYST_CLUSTER).addTags(BlockTags.IRON_ORES, BlockTags.COPPER_ORES)
                .addOptional(ResourceLocation.fromNamespaceAndPath("pigsteel", "porkslag"))
                .addOptionalTag(ResourceLocation.fromNamespaceAndPath("c", "ores/lead"))
                .addOptionalTag(ResourceLocation.fromNamespaceAndPath("c", "ores/zinc"));

        this.tag(DMHTags.CHANNELS_LIGHTNING).add(JUKEBOX);
    }

}
