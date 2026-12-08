
package com.epicmmocore.stamina;

import org.bukkit.entity.Player;

import com.epicmmocore.integration.MMOCoreHook;

public class StaminaSync {

    private StaminaSync() {
    }

    /**
     * Obtiene la Estamina actual desde MMOCore.
     */
    public static double getCurrent(Player player) {
        return MMOCoreHook.getStamina(player);
    }

    /**
     * Comprueba si el jugador tiene Estamina suficiente.
     */
    public static boolean canConsume(Player player, double amount) {

        if (amount < 0) {
            return false;
        }

        return getCurrent(player) >= amount;
    }

}
