package ltd.pepper.trashcan.config;

import ch.jalu.configme.SettingsHolder;
import ch.jalu.configme.properties.Property;
import ltd.pepper.trashcan.config.bean.DisposalMatchers;

import static ch.jalu.configme.properties.PropertyInitializer.*;

public class DisposalSettings implements SettingsHolder {

    Property<DisposalMatchers> matchers = newBeanProperty(DisposalMatchers.class,"matchers", new DisposalMatchers());
    Property<String> entryPoint = newProperty("entry-point", "redirect void-checker");
    private DisposalSettings() {}
}