
package com.epicmmocore.integration;

import net.neoforged.fml.ModList;

public class IntegrationStatus {

    private IntegrationStatus() {
    }

    public static boolean isEpicFightLoaded() {
        return ModList.get().isLoaded("epicfight");
    }

    public static boolean isMMOCoreLoaded() {
        return org.bukkit.Bukkit.getPluginManager()
                .getPlugin("MMOCore") != null;
    }

}
