package com.enderdevelopment.plugin;

import org.bukkit.plugin.java.JavaPlugin;

public final class Main extends JavaPlugin {
    @Override
    public void onEnable() {
        RomanceCommand romanceCommand = new RomanceCommand(this);
        getCommand("romance").setExecutor(romanceCommand);
        getCommand("romance").setTabCompleter(romanceCommand);
        getLogger().info("AnimeRomance enabled with consensual, non-graphic adult romance content.");
    }

    @Override
    public void onDisable() {
        getLogger().info("AnimeRomance disabled.");
    }
}
