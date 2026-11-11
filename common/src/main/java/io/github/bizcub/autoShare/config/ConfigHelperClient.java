package io.github.bizcub.autoShare.config;

import io.github.bizcub.autoShare.Main;
import io.github.bizcub.simpleConfigLib.autoconfig.gui.ConfigScreens;
import net.minecraft.client.gui.screens.Screen;

public class ConfigHelperClient {

    public static Screen getScreen(Screen parent) {
        return ConfigScreens.open(Main.MOD_ID, parent);
    }
}
