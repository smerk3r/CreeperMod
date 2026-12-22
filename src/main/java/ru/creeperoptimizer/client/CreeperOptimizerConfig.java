package ru.creeperoptimizer.client;

import net.fabricmc.loader.api.FabricLoader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class CreeperOptimizerConfig {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("creeper-optimizer.properties");
    public static boolean reducedParticles;
    public static boolean entityDistance;
    public static boolean dynamicFps;
    public static boolean hasParticleBackup;
    public static String originalParticles = "ALL";
    public static boolean hasEntityDistanceBackup;
    public static double originalEntityDistance = 1.0;
    public static boolean hasFpsBackup;
    public static int originalMaxFps = 120;

    private CreeperOptimizerConfig() {}

    public static void load() {
        Properties p = new Properties();
        try {
            if (Files.exists(FILE)) {
                try (var in = Files.newInputStream(FILE)) { p.load(in); }
            }
            reducedParticles = Boolean.parseBoolean(p.getProperty("reducedParticles", "false"));
            entityDistance = Boolean.parseBoolean(p.getProperty("entityDistance", "false"));
            dynamicFps = Boolean.parseBoolean(p.getProperty("dynamicFps", "false"));
            hasParticleBackup = Boolean.parseBoolean(p.getProperty("hasParticleBackup", "false"));
            originalParticles = p.getProperty("originalParticles", "ALL");
            hasEntityDistanceBackup = Boolean.parseBoolean(p.getProperty("hasEntityDistanceBackup", "false"));
            originalEntityDistance = parseDouble(p.getProperty("originalEntityDistance"), 1.0);
            hasFpsBackup = Boolean.parseBoolean(p.getProperty("hasFpsBackup", "false"));
            originalMaxFps = parseInt(p.getProperty("originalMaxFps"), 120);
        } catch (IOException e) {
            System.err.println("[Creeper Optimizer] Config load failed: " + e.getMessage());
        }
    }

    public static void save() {
        Properties p = new Properties();
        p.setProperty("reducedParticles", Boolean.toString(reducedParticles));
        p.setProperty("entityDistance", Boolean.toString(entityDistance));
        p.setProperty("dynamicFps", Boolean.toString(dynamicFps));
        p.setProperty("hasParticleBackup", Boolean.toString(hasParticleBackup));
        p.setProperty("originalParticles", originalParticles);
        p.setProperty("hasEntityDistanceBackup", Boolean.toString(hasEntityDistanceBackup));
        p.setProperty("originalEntityDistance", Double.toString(originalEntityDistance));
        p.setProperty("hasFpsBackup", Boolean.toString(hasFpsBackup));
        p.setProperty("originalMaxFps", Integer.toString(originalMaxFps));
        try {
            Files.createDirectories(FILE.getParent());
            try (var out = Files.newOutputStream(FILE)) { p.store(out, "Creeper Optimizer settings"); }
        } catch (IOException e) {
            System.err.println("[Creeper Optimizer] Config save failed: " + e.getMessage());
        }
    }

    private static double parseDouble(String value, double fallback) {
        try { return value == null ? fallback : Double.parseDouble(value); }
        catch (NumberFormatException ignored) { return fallback; }
    }
    private static int parseInt(String value, int fallback) {
        try { return value == null ? fallback : Integer.parseInt(value); }
        catch (NumberFormatException ignored) { return fallback; }
    }
}
