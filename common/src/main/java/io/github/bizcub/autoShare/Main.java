package io.github.bizcub.autoShare;

import io.github.bizcub.autoShare.config.SimpleConfig;
import net.minecraft.server.MinecraftServer;

import java.util.function.Consumer;

public class Main {
    public static final String MOD_ID = "auto_share";

    public static MinecraftServer server;

    private static final Consumer<SimpleConfig> ON_CHANGE = cfg -> {
        MinecraftServer currentServer = server;
        if (currentServer != null) currentServer.execute(() -> PackSender.sendAll(currentServer));
    };

    public static void init() {
        SimpleConfig.getInstance().onChange(ON_CHANGE);
    }
}
