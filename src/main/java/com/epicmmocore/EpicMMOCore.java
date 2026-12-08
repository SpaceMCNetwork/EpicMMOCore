
package com.epicmmocore;

import org.bukkit.plugin.java.JavaPlugin;

import com.epicmmocore.config.ConfigManager;

public class EpicMMOCore extends JavaPlugin {

    private static EpicMMOCore instance;

    @Override
    public void onEnable() {

        instance = this;

        getLogger().info("Initializing EpicMMOCore...");

        if (getServer().getPluginManager()
                .getPlugin("MMOCore") == null) {

            getLogger().severe("MMOCore was not found!");
            getServer().getPluginManager()
                    .disablePlugin(this);
            return;
        }

        ConfigManager.load(getDataFolder());

        getLogger().info("MMOCore detected!");
        getLogger().info("EpicMMOCore enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("EpicMMOCore disabled.");
    }

    public static EpicMMOCore getInstance() {
        return instance;
    }
}
