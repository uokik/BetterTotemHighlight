package net.uokik.bettertotemhighlight.client.config;


import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class TotemConfigManager {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path PATH = FabricLoader.getInstance().getConfigDir().resolve("bettertotemhighlight.json");

    private static TotemConfig config = new TotemConfig();

    public static TotemConfig get() { return config; }

    public static void load() {
        if (!Files.exists(PATH)) { save(); return; }
        try {
            config = GSON.fromJson(Files.readString(PATH), TotemConfig.class);
            if (config == null) config = new TotemConfig();
        } catch (Exception e) {
            config = new TotemConfig();
        }
    }

    public static void save() {
        try {
            Files.createDirectories(PATH.getParent());
            Files.writeString(PATH, GSON.toJson(config));
        } catch (IOException ignored) {}
    }
}
