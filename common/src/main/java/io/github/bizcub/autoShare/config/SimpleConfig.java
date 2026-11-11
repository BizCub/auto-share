package io.github.bizcub.autoShare.config;

import io.github.bizcub.autoShare.Main;
import io.github.bizcub.simpleConfigLib.autoconfig.ConfigHolder;
import io.github.bizcub.simpleConfigLib.autoconfig.annotation.AutoConfig;
import io.github.bizcub.simpleConfigLib.autoconfig.annotation.ListConfig;
import io.github.bizcub.simpleConfigLib.autoconfig.annotation.Tooltip;

import java.util.ArrayList;
import java.util.List;

@AutoConfig(name = Main.MOD_ID, translate = true)
public class SimpleConfig {

    public static ConfigHolder<SimpleConfig> getInstance() {
        return ConfigHolder.register(SimpleConfig.class);
    }

    @Tooltip
    public boolean arePacksRequired = false;

    @ListConfig(expanded = true, translateElements = true)
    public List<LinkProfile> linkProfiles = new ArrayList<>();

    public static class LinkProfile {
        public boolean isEnabled = true;

        public List<String> links = new ArrayList<>();
    }
}
