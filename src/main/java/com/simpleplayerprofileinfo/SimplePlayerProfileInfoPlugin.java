package com.simpleplayerprofileinfo;

import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

public final class SimplePlayerProfileInfoPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        saveDefaultConfig();

        ProfileCommand profileCommandExecutor = new ProfileCommand(this);

        PluginCommand profileCommand = getCommand("profile");
        PluginCommand pluginCommand = getCommand("simpleplayerprofileinfo");

        if (profileCommand == null || pluginCommand == null) {
            getLogger().severe("Commands 'profile' and/or 'simpleplayerprofileinfo' are missing from plugin.yml. Disabling plugin.");
            getServer().getPluginManager().disablePlugin(this);
            return;
        }

        profileCommand.setExecutor(profileCommandExecutor);
        profileCommand.setTabCompleter(profileCommandExecutor);

        pluginCommand.setExecutor(profileCommandExecutor);
        pluginCommand.setTabCompleter(profileCommandExecutor);
    }
}
