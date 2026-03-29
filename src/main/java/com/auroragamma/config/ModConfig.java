package com.auroragamma.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.*;
import java.nio.file.Path;

public class ModConfig {
    private static final Logger LOGGER = LoggerFactory.getLogger("AuroraGamma");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_PATH = FabricLoader.getInstance().getConfigDir().resolve("auroragamma.json");

    public double gammaValue = 1.0;


    private static ModConfig instance;

    public static ModConfig get() {
        if (instance == null) instance = load();
        return instance;
    }


    public static ModConfig load() {
        File file = CONFIG_PATH.toFile();
        if (file.exists()) {
            try (Reader reader = new FileReader(file)) {
                instance = GSON.fromJson(reader, ModConfig.class);
                if (instance != null) return instance;
            } catch (IOException e) {
                LOGGER.warn("Could not load AuroraGamma config, using defaults.", e);
            }
        }
        instance = new ModConfig();
        return instance;
    }

    public static void save() {
        try (Writer writer = new FileWriter(CONFIG_PATH.toFile())) {
            GSON.toJson(instance, writer);
        } catch (IOException e) {
            LOGGER.warn("Could not save AuroraGamma config.", e);
        }
    }
}
