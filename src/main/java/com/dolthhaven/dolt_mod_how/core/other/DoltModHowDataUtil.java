package com.dolthhaven.dolt_mod_how.core.other;

import com.dolthhaven.dolt_mod_how.core.util.Consts;
import com.dolthhaven.dolt_mod_how.core.util.RegUtil;

public class DoltModHowDataUtil {
    public static void registerData() {
        changeBlockProperties();
    }

    public static void changeBlockProperties() {
        RegUtil.block$(Consts.OBSIDIAN_DIAMOND_ORE.loc()).ifPresent(ditr -> {
            ditr.defaultBlockState().destroySpeed = 25f;
        });
    }
}
