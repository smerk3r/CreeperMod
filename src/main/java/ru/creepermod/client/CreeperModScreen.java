package ru.creepermod.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class CreeperModScreen extends Screen {
    private String page = "home";

    public CreeperModScreen() {
        super(Text.literal("CreeperMOD"));
    }

    @Override
    protected void init() {
        clearChildren();
        int center = width / 2;
        int top = Math.max(80, height / 2 - 56);
        if ("home".equals(page)) {
            addDrawableChild(button("Функции", center - 105, top, () -> page = "functions"));
            addDrawableChild(button("Настройки", center - 105, top + 28, () -> page = "settings"));
            addDrawableChild(button("Помощник", center - 105, top + 56, () -> page = "assistant"));
            addDrawableChild(button("Закрыть", center - 105, top + 92, this::close));
        } else if ("functions".equals(page)) {
            addDrawableChild(toggleButton("Умное ограничение эффектов", CreeperConfig.reducedParticles,
                    center - 145, top, () -> CreeperConfig.reducedParticles = !CreeperConfig.reducedParticles));
            addDrawableChild(toggleButton("Кэш движущихся блоков", CreeperConfig.movingBlockCacheEnabled,
                    center - 145, top + 29, () -> CreeperConfig.movingBlockCacheEnabled = !CreeperConfig.movingBlockCacheEnabled));
            addDrawableChild(toggleButton("Проверка видимости мобов", CreeperConfig.mobVisibilityEnabled,
                    center - 145, top + 58, () -> CreeperConfig.mobVisibilityEnabled = !CreeperConfig.mobVisibilityEnabled));
            addDrawableChild(toggleButton("Адаптивный туман", CreeperConfig.adaptiveFogEnabled,
                    center - 145, top + 87, () -> CreeperConfig.adaptiveFogEnabled = !CreeperConfig.adaptiveFogEnabled));
            addDrawableChild(button("Назад", center - 105, height - 38, () -> page = "home"));
        } else {
            addDrawableChild(button("Назад", center - 105, height - 48, () -> page = "home"));
            if ("settings".equals(page)) {
                addDrawableChild(toggleButton("Помощник", CreeperConfig.assistantEnabled,
                        center - 105, top, () -> CreeperConfig.assistantEnabled = !CreeperConfig.assistantEnabled));
            }
        }
    }

    private ButtonWidget button(String label, int x, int y, Runnable action) {
        return ButtonWidget.builder(Text.literal(label), b -> {
            action.run();
            if (client != null && client.currentScreen == this) init();
        }).dimensions(x, y, 210, 22).build();
    }

    private ButtonWidget toggleButton(String label, boolean enabled, int x, int y, Runnable toggle) {
        return ButtonWidget.builder(Text.literal(label + ": " + onOff(enabled)), b -> {
            toggle.run();
            CreeperConfig.save();
            if (client != null && client.currentScreen == this) init();
        }).dimensions(x, y, 290, 22).build();
    }

    private static String onOff(boolean value) {
        return value ? "ВКЛ" : "ВЫКЛ";
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        int panelWidth = Math.min(420, width - 28);
        int left = (width - panelWidth) / 2;
        int top = Math.max(24, height / 2 - 112);
        int panelHeight = "functions".equals(page) ? 250 : 220;
        context.fill(left, top, left + panelWidth, top + panelHeight, 0xEE171321);
        context.fill(left, top, left + panelWidth, top + 2, 0xFF9B5CFF);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal("CreeperMOD"),
                width / 2, top + 14, 0xFFFFFFFF);

        String subtitle = switch (page) {
            case "functions" -> "Функции оптимизации — ВКЛ / ВЫКЛ";
            case "settings" -> "Настройки";
            case "assistant" -> "Крипер-помощник";
            default -> "Лёгкая оптимизация Minecraft";
        };
        context.drawCenteredTextWithShadow(textRenderer, Text.literal(subtitle),
                width / 2, top + 34, 0xFFBDA5E8);

        if ("functions".equals(page)) {
            drawLine(context, "Переключатели сохраняются после перезапуска.", top + 158);
            drawLine(context, "Новые оптимизации пока не влияют на игру.", top + 176);
            drawLine(context, "Они будут активированы после реализации.", top + 194);
        } else if ("assistant".equals(page)) {
            drawLine(context, "Крипер-помощник показывает подсказки.", top + 76);
            drawLine(context, "Подсказки не управляют персонажем.", top + 98);
        } else if ("settings".equals(page)) {
            drawLine(context, "Настройки сохраняются в config/creepermod.properties.", top + 88);
            drawLine(context, "Графические настройки Minecraft не сбрасываются.", top + 110);
        } else {
            drawLine(context, "Открой раздел «Функции», чтобы включить модули.", top + 82);
            drawLine(context, "Меню открывается клавишей 0.", top + 104);
        }

        super.render(context, mouseX, mouseY, delta);
    }

    private void drawLine(DrawContext context, String value, int y) {
        context.drawTextWithShadow(textRenderer, Text.literal(value), width / 2 - 180, y, 0xFFE7E0F2);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
