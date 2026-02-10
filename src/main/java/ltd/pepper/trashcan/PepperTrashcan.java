package ltd.pepper.trashcan;

import ltd.pepper.trashcan.config.ConfigManager;
import org.bukkit.plugin.java.JavaPlugin;

public final class PepperTrashcan extends JavaPlugin {
    ConfigManager configManager;
    @Override
    public void onEnable() {
        // Plugin startup logic
        configManager = new ConfigManager(getDataFolder());
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
