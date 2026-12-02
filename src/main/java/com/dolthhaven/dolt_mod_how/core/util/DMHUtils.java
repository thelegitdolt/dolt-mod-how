package com.dolthhaven.dolt_mod_how.core.util;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nullable;
import java.util.List;
import java.util.function.Predicate;

public class DMHUtils {

    public static class Constants {
        public static final String ALEXS_CAVES = "alexscaves";
        public static final String ATMOSPHERIC = "atmospheric";
        public static final String BLASTED_BARRENS = "blasted_barrens";
        public static final String BREWING_AND_CHEWING = "brewinandchewin";


        public static final String CAVE_DELIGHT = "cavedelight";
        public static final String DOOM_AND_GLOOM = "doom_and_gloom";
        public static final String ENVIRONMENTAL = "environmental";
        public static final String FARMERS_DELIGHT = "farmersdelight";
        public static final String MOWZIES_MOBS = "mowziesmobs";
        public static final String NEAPOLITAN = "neapolitan";
        public static final String JNE = "netherexp";
        public static final String UPGRADE_AQUATIC = "upgrade_aquatic";
        public static final String SPAWN = "spawn";
        public static final String SPECIES = "species";
        public static final String WINDSWEPT = "windswept";
        public static final String WILDER_FLOWERS = "wilderflowers";
        public static final String WOODWORKS = "woodworks";


        public static final ResourceLocation FALLEN_LEAVES = new ResourceLocation(SPAWN,"fallen_leaves");

        public static final ResourceLocation ALPHACENE_MOSS_CARPET = new ResourceLocation(SPECIES,"alphacene_moss_carpet");
        public static final ResourceLocation DRY_MOSS_CARPET = new ResourceLocation(WINDSWEPT,"dry_moss_carpet");
        public static final ResourceLocation RED_ALGAE_CARPET = new ResourceLocation(SPAWN,"red_algae_carpet");

        public static final ResourceLocation MOODY_WILDFLOWERS = new ResourceLocation(WILDER_FLOWERS,"moody_wildflowers");
        public static final ResourceLocation CHEERY_WILDFLOWERS = new ResourceLocation(WILDER_FLOWERS,"cheery_wildflowers");
        public static final ResourceLocation HOPEFUL_WILDFLOWERS = new ResourceLocation(WILDER_FLOWERS,"hopeful_wildflowers");


        public static final List<ResourceLocation> SHOULD_MAKE_REPLACEABLE = List
                .of(HOPEFUL_WILDFLOWERS, CHEERY_WILDFLOWERS, MOODY_WILDFLOWERS, FALLEN_LEAVES, ALPHACENE_MOSS_CARPET, DRY_MOSS_CARPET, RED_ALGAE_CARPET);


        public static boolean runData() {
            for (String str : new String[]{ALEXS_CAVES, ATMOSPHERIC, BLASTED_BARRENS, NEAPOLITAN, UPGRADE_AQUATIC, ENVIRONMENTAL, MOWZIES_MOBS, DOOM_AND_GLOOM, WOODWORKS, BREWING_AND_CHEWING}) {
                if (!ModList.get().isLoaded(str)) {
                    return false;
                }
            }
            return true;
        }
    }

    @Nullable
    public static LivingEntity getClosestEntityTo(Entity entity, Predicate<LivingEntity> entityPredicate) {
        Vec3 pos = entity.position();
        List<LivingEntity> effectiveEntities = entity.level().getEntitiesOfClass(LivingEntity.class,
                new AABB(pos, pos.add(1, 1, 1)).inflate(6, 6, 6), entityPredicate);
        return entity.level().getNearestEntity(effectiveEntities, TargetingConditions.DEFAULT,null,  pos.x, pos.y, pos.z);
    }

    public static boolean alexCavesLoaded() {
        return ModList.get().isLoaded(Constants.ALEXS_CAVES);
    }

    public static boolean cavernsChasmsLoaded() {
        return ModList.get().isLoaded(Constants.CAVERNS_AND_CHASMS);
    }
}
