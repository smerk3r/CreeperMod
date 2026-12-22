package ru.creepermod.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public final class CreeperModClient implements ClientModInitializer {
    public static final String MOD_ID = "creepermod";
    private static KeyBinding openMenuKey;
    private static boolean lowHealthHintShown;

    @Override
    public void onInitializeClient() {
        CreeperConfig.load();
        openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.creepermod.open_menu",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_0,
                KeyBinding.Category.MISC
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenuKey.wasPressed()) {
                if (client.currentScreen == null) {
                    client.setScreen(new CreeperModScreen());
                }
            }

            if (client.player == null || !CreeperConfig.assistantEnabled) {
                lowHealthHintShown = false;
                return;
            }

            float health = client.player.getHealth();
            if (health <= 6.0f && !lowHealthHintShown) {
                client.player.sendMessage(Text.literal("Крипер: здоровье низкое. Будь осторожен!"), true);
                lowHealthHintShown = true;
            } else if (health > 8.0f) {
                lowHealthHintShown = false;
            }
        });
    }

    public static MinecraftClient client() {
        return MinecraftClient.getInstance();
    }
}
