package com.epicmmocore.integration;

import com.epicmmocore.stamina.StaminaManager;
import org.bukkit.entity.Player;

public class EpicFightHook {

    private EpicFightHook() {
    }

    /**
     * Comprueba si el jugador tiene suficiente
     * Estamina para realizar una acción.
     */
    public static boolean hasStamina(Player player, double amount) {
        return StaminaManager.hasStamina(player, amount);
    }

    /**
     * Obtiene la Estamina disponible.
     */
    public static double getStamina(Player player) {
        return StaminaManager.getStamina(player);
    }
}
