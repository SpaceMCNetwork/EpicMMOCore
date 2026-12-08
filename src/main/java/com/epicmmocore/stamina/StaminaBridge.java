
package com.epicmmocore.stamina;

import org.bukkit.entity.Player;

public class StaminaBridge {

    private StaminaBridge() {
    }

    public static boolean canPerform(
            Player player,
            StaminaAction action
    ) {
        if (!StaminaManager.isEnabled(action)) {
            return true;
        }

        double cost = StaminaManager.getCost(action);

        return StaminaManager.hasStamina(player, cost);
    }

}
