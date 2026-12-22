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
    public static boolean reducedParticles = false;
    public static boolean movingBlockCacheEnabled = false;
    public static boolean mobVisibilityEnabled = false;
    public static boolean adaptiveFogEnabled = false;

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
            reducedParticles = Boolean.parseBoolean(p.getProperty("reducedParticles", "false"));
            movingBlockCacheEnabled = Boolean.parseBoolean(p.getProperty("movingBlockCache", "false"));
            mobVisibilityEnabled = Boolean.parseBoolean(p.getProperty("mobVisibility", "false"));
            adaptiveFogEnabled = Boolean.parseBoolean(p.getProperty("adaptiveFog", "false"));
        } catch (IOException e) {
            System.err.println("[CreeperMOD] Could not load config: " + e.getMessage());
        }
    }

    public static void save() {
        Properties p = new Properties();
        p.setProperty("assistant", Boolean.toString(assistantEnabled));
        p.setProperty("reducedParticles", Boolean.toString(reducedParticles));
        p.setProperty("movingBlockCache", Boolean.toString(movingBlockCacheEnabled));
        p.setProperty("mobVisibility", Boolean.toString(mobVisibilityEnabled));
        p.setProperty("adaptiveFog", Boolean.toString(adaptiveFogEnabled));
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
