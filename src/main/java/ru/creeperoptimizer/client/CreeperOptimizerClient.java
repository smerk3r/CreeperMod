package ru.creeperoptimizer.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.particle.ParticlesMode;
import org.lwjgl.glfw.GLFW;

public final class CreeperOptimizerClient implements ClientModInitializer {
    public static final String MOD_ID = "creeperoptimizer";
    private static KeyBinding openMenuKey;

    @Override
    public void onInitializeClient() {
        CreeperOptimizerConfig.load();
        openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.creeperoptimizer.open_menu",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                KeyBinding.Category.MISC
        ));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenuKey.wasPressed()) {
                if (client.currentScreen == null) client.setScreen(new CreeperOptimizerScreen());
            }
            applyOptimizations(client);
        });
    }

    private static void applyOptimizations(MinecraftClient client) {
        if (CreeperOptimizerConfig.reducedParticles) {
            if (!CreeperOptimizerConfig.hasParticleBackup) {
                CreeperOptimizerConfig.originalParticles = client.options.getParticles().getValue().name();
                CreeperOptimizerConfig.hasParticleBackup = true;
                CreeperOptimizerConfig.save();
            }
            client.options.getParticles().setValue(ParticlesMode.MINIMAL);
        } else if (CreeperOptimizerConfig.hasParticleBackup) {
            client.options.getParticles().setValue(parseParticles(CreeperOptimizerConfig.originalParticles));
            CreeperOptimizerConfig.hasParticleBackup = false;
            CreeperOptimizerConfig.save();
        }

        if (CreeperOptimizerConfig.entityDistance) {
            if (!CreeperOptimizerConfig.hasEntityDistanceBackup) {
                CreeperOptimizerConfig.originalEntityDistance = client.options.getEntityDistanceScaling().getValue();
                CreeperOptimizerConfig.hasEntityDistanceBackup = true;
                CreeperOptimizerConfig.save();
            }
            client.options.getEntityDistanceScaling().setValue(0.5);
        } else if (CreeperOptimizerConfig.hasEntityDistanceBackup) {
            client.options.getEntityDistanceScaling().setValue(CreeperOptimizerConfig.originalEntityDistance);
            CreeperOptimizerConfig.hasEntityDistanceBackup = false;
            CreeperOptimizerConfig.save();
        }

        if (CreeperOptimizerConfig.dynamicFps) {
            if (!CreeperOptimizerConfig.hasFpsBackup) {
                CreeperOptimizerConfig.originalMaxFps = client.options.getMaxFps().getValue();
                CreeperOptimizerConfig.hasFpsBackup = true;
                CreeperOptimizerConfig.save();
            }
            int target = client.isWindowFocused() ? CreeperOptimizerConfig.originalMaxFps : 30;
            if (client.options.getMaxFps().getValue() != target) client.options.getMaxFps().setValue(target);
        } else if (CreeperOptimizerConfig.hasFpsBackup) {
            client.options.getMaxFps().setValue(CreeperOptimizerConfig.originalMaxFps);
            CreeperOptimizerConfig.hasFpsBackup = false;
            CreeperOptimizerConfig.save();
        }
    }

    private static ParticlesMode parseParticles(String value) {
        try { return ParticlesMode.valueOf(value); }
        catch (IllegalArgumentException | NullPointerException ignored) { return ParticlesMode.ALL; }
    }
}
