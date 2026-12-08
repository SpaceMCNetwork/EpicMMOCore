package com.epicmmocore.config;

public class StaminaConfig {

    private StaminaConfig() {
    }

    // Activar o desactivar acciones
    public static boolean ATTACKS_ENABLED = false;
    public static boolean DODGE_ENABLED = true;
    public static boolean GUARD_ENABLED = true;
    public static boolean SKILLS_ENABLED = true;

    // Costes de Estamina
    public static double ATTACK_COST = 5.0;
    public static double DODGE_COST = 15.0;
    public static double GUARD_COST = 2.0;
    public static double SKILL_COST = 10.0;

    // Integración
    public static boolean USE_MMOCORE = true;
    public static boolean DISABLE_EPICFIGHT_REGENERATION = true;

}
