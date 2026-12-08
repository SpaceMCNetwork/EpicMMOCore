package com.epicmmocore.integration;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import net.Indyuce.mmocore.api.player.PlayerData;

public class MMOCoreHook {

    private MMOCoreHook() {
    }

    public static boolean isAvailable() {
        return Bukkit.getPluginManager()
                .getPlugin("MMOCore") != null;
    }

    public static double getStamina(Player player) {

        if (!isAvailable()) {
            return 0;
        }

        PlayerData data = PlayerData.get(player);

        if (data == null) {
            return 0;
        }

        return data.getStamina();
    }
}
