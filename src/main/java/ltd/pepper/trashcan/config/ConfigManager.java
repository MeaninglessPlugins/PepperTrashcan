package ltd.pepper.trashcan.config;

import ch.jalu.configme.SettingsManager;
import ch.jalu.configme.SettingsManagerBuilder;
import lombok.Getter;

import java.io.File;
import java.nio.file.Path;

public class ConfigManager {

    private final Path configPath;
    @Getter
    private SettingsManager disposalSettingsManager;

    public ConfigManager(File dataFolder) {
        this.configPath = new File(dataFolder, "disposal-processor.yml").toPath();
        this.load();
    }

    public void load() {
        this.disposalSettingsManager = SettingsManagerBuilder
                .withYamlFile(configPath)
                .configurationData(DisposalSettings.class)
                .useDefaultMigrationService()
                .create();
    }

    public void reload() {
        disposalSettingsManager.reload();
    }
}