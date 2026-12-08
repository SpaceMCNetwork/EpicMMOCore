
package com.epicmmocore.integration;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

import net.Indyuce.mmocore.api.player.PlayerData;

public class MMOCoreHook {

    private MMOCoreHook() {
    }

    public static boolean isAvailable() {
        Plugin plugin = Bukkit.getPluginManager()
                .getPlugin("MMOCore");

        return plugin != null && plugin.isEnabled();
    }

    public static double getStamina(Player player) {

        if (!isAvailable() || player == null) {
            return 0;
        }

        PlayerData data = PlayerData.get(player);

        if (data == null) {
            return 0;
        }

        return data.getStamina();
    }

    public static boolean hasStamina(
            Player player,
            double amount
    ) {
        if (amount < 0) {
            return false;
        }

        return getStamina(player) >= amount;
    }
}
