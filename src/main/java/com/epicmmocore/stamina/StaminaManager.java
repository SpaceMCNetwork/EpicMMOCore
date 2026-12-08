package com.epicmmocore.stamina;

import org.bukkit.entity.Player;

import com.epicmmocore.integration.MMOCoreHook;

public class StaminaManager {

    private StaminaManager() {
    }

    public static double getStamina(Player player) {
        return MMOCoreHook.getStamina(player);
    }

    public static boolean hasStamina(Player player, double amount) {

        if (amount < 0) {
            return false;
        }

        return getStamina(player) >= amount;
    }
}
