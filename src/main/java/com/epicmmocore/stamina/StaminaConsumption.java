
package com.epicmmocore.stamina;

import org.bukkit.entity.Player;

public class StaminaConsumption {

    private StaminaConsumption() {
    }

    public static boolean request(
            Player player,
            StaminaAction action
    ) {
        if (!StaminaManager.isEnabled(action)) {
            return true;
        }

        return StaminaBridge.canPerform(player, action);
    }

}
