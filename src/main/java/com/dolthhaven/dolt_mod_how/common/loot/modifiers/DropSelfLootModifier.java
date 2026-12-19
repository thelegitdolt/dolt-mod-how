package com.dolthhaven.dolt_mod_how.common.loot.modifiers;

import com.google.common.base.Suppliers;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.properties.SlabType;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParam;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.function.Supplier;

public class DropSelfLootModifier extends LootModifier {
    private final boolean silkTouch;
    private final boolean shears;

    public boolean reqSilkTouch() {
        return silkTouch;
    }

    public boolean reqShears() {
        return shears;
    }

    public static final Supplier<MapCodec<DropSelfLootModifier>> CODEC = Suppliers.memoize(() ->
            RecordCodecBuilder.mapCodec(inst -> codecStart(inst).and(inst.group(
                    Codec.BOOL.optionalFieldOf("silkTouch", false).forGetter(DropSelfLootModifier::reqSilkTouch),
                    Codec.BOOL.optionalFieldOf("shears", false).forGetter(DropSelfLootModifier::reqShears))
            ).apply(inst, DropSelfLootModifier::new)));

    protected DropSelfLootModifier(LootItemCondition[] conditionsIn, boolean silkTouch, boolean shears) {
        super(conditionsIn);
        this.silkTouch = silkTouch;
        this.shears = shears;
    }

    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        BlockState state = context.getParamOrNull(LootContextParams.BLOCK_STATE);
        if (state != null) {
            generatedLoot.clear();
            if (checkCarefulnessRequirements(context)) {
                simulateNormalBreaking(state, generatedLoot);
            }
        } return generatedLoot;
    }

    private boolean checkCarefulnessRequirements(LootContext context) {
        Entity entity = context.getParamOrNull(LootContextParams.THIS_ENTITY);

        if (entity instanceof Player player) {
            ItemStack stack = player.getItemInHand(InteractionHand.MAIN_HAND);

            boolean shearsCheck = shears && !stack.is(Tags.Items.TOOLS_SHEAR);
            boolean silkTouchCheck = silkTouch && !hasSilkTouch(context.getLevel(), stack);
            return shearsCheck && silkTouchCheck;
        } else {
            return !shears && !silkTouch;
        }
    }

    private static boolean hasSilkTouch(Level level, ItemStack stack) {
        Optional<Holder.Reference<Enchantment>> enchant = level.registryAccess().registryOrThrow(Registries.ENCHANTMENT).getHolder(Enchantments.SILK_TOUCH.location());
        return enchant.map(e -> stack.getEnchantmentLevel(e) > 0).orElse(false);
    }

    private static void simulateNormalBreaking(BlockState state, ObjectArrayList<ItemStack> loot) {
        if (state.getBlock() instanceof SlabBlock slab && state.getValue(SlabBlock.TYPE) == SlabType.DOUBLE) {
            loot.add(new ItemStack(slab.asItem(), 2));
        } else {
            for (Property<?> property : state.getProperties()) {
                if (property.getName().equals("half") && state.getValue(property) instanceof DoubleBlockHalf half && half == DoubleBlockHalf.UPPER) {
                    return;
                }
            }
            loot.add(new ItemStack(state.getBlock().asItem(), 1));
        }
    }

    @Override
    public MapCodec<? extends IGlobalLootModifier> codec() {
        return CODEC.get();
    }
}
