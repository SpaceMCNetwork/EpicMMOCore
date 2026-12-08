
package com.epicmmocore.config;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;

import org.bukkit.configuration.file.YamlConfiguration;

public class ConfigManager {

    private static File configFile;
    private static YamlConfiguration config;

    private ConfigManager() {
    }

    public static void load(File dataFolder) {

        if (!dataFolder.exists()) {
            dataFolder.mkdirs();
        }

        configFile = new File(dataFolder, "epicmmocore.yml");

        if (!configFile.exists()) {
            saveDefaults();
        }

        config = YamlConfiguration.loadConfiguration(configFile);

        StaminaConfig.DODGE_ENABLED =
                config.getBoolean("consumption.dodge", true);

        StaminaConfig.GUARD_ENABLED =
                config.getBoolean("consumption.guard", true);

        StaminaConfig.SKILLS_ENABLED =
                config.getBoolean("consumption.skills", true);

        StaminaConfig.ATTACKS_ENABLED =
                config.getBoolean("consumption.attacks", false);

        StaminaConfig.DODGE_COST =
                config.getDouble("costs.dodge", 15.0);

        StaminaConfig.GUARD_COST =
                config.getDouble("costs.guard", 2.0);

        StaminaConfig.SKILL_COST =
                config.getDouble("costs.skills", 10.0);

        StaminaConfig.ATTACK_COST =
                config.getDouble("costs.attacks", 5.0);
    }

    private static void saveDefaults() {

        try {
            Files.createDirectories(configFile.getParentFile().toPath());

            try (InputStream input =
                    ConfigManager.class.getResourceAsStream(
                            "/epicmmocore.yml")) {

                if (input != null) {
                    Files.copy(input, configFile.toPath());
                    return;
                }
            }

            config = new YamlConfiguration();

            config.set("consumption.attacks", false);
            config.set("consumption.dodge", true);
            config.set("consumption.guard", true);
            config.set("consumption.skills", true);

            config.set("costs.attacks", 5.0);
            config.set("costs.dodge", 15.0);
            config.set("costs.guard", 2.0);
            config.set("costs.skills", 10.0);

            config.save(configFile);

        } catch (IOException exception) {
            throw new RuntimeException(
                    "Could not create EpicMMOCore configuration",
                    exception
            );
        }
    }

    public static YamlConfiguration getConfig() {
        return config;
    }
}
