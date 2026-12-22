package ru.creepermod.client;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class CreeperConfig {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir()
            .resolve("creepermod.properties");

    public static boolean assistantEnabled = true;
    public static boolean showExperimental = true;
    public static boolean reducedParticles = false;

    private CreeperConfig() {}

    public static void load() {
        Properties p = new Properties();
        try {
            if (Files.exists(FILE)) {
                try (var in = Files.newInputStream(FILE)) {
                    p.load(in);
                }
            }
            assistantEnabled = Boolean.parseBoolean(p.getProperty("assistant", "true"));
            showExperimental = Boolean.parseBoolean(p.getProperty("experimental", "true"));
            reducedParticles = Boolean.parseBoolean(p.getProperty("reducedParticles", "false"));
        } catch (IOException e) {
            System.err.println("[CreeperMOD] Could not load config: " + e.getMessage());
        }
    }

    public static void save() {
        Properties p = new Properties();
        p.setProperty("assistant", Boolean.toString(assistantEnabled));
        p.setProperty("experimental", Boolean.toString(showExperimental));
        p.setProperty("reducedParticles", Boolean.toString(reducedParticles));
        try {
            Files.createDirectories(FILE.getParent());
            try (var out = Files.newOutputStream(FILE)) {
                p.store(out, "CreeperMOD settings");
            }
        } catch (IOException e) {
            System.err.println("[CreeperMOD] Could not save config: " + e.getMessage());
        }
    }
}
