package com.epicmmocore;

import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModList;

@Mod(EpicMMOCore.MOD_ID)
public class EpicMMOCore {

    public static final String MOD_ID = "epicmmocore";

    public EpicMMOCore() {

        System.out.println("[EpicMMOCore] Initializing...");

        if (ModList.get().isLoaded("epicfight")) {
            System.out.println("[EpicMMOCore] Epic Fight detected.");
        } else {
            System.out.println("[EpicMMOCore] Epic Fight not detected.");
        }

        System.out.println("[EpicMMOCore] Initialization complete.");
    }
}
