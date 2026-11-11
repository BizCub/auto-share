package io.github.bizcub.autoShare;

import io.github.bizcub.autoShare.config.SimpleConfig;
import net.minecraft.server.MinecraftServer;

import java.util.function.Consumer;

public class Main {
    public static final String MOD_ID = "auto_share";

    public static MinecraftServer server;

    private static final Consumer<SimpleConfig> ON_SAVE = cfg -> {
        if (server != null) PackSender.sendAll(server);
    };

    public static void init() {
        SimpleConfig.getInstance().onSave(ON_SAVE);
    }
}
