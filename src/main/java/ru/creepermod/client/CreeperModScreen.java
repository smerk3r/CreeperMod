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
        int top = Math.max(54, height / 2 - 72);
        if ("home".equals(page)) {
            addDrawableChild(button("Функции", center - 105, top, () -> page = "functions"));
            addDrawableChild(button("Настройки", center - 105, top + 28, () -> page = "settings"));
            addDrawableChild(button("Помощник", center - 105, top + 56, () -> page = "assistant"));
            addDrawableChild(button("Закрыть", center - 105, top + 92, () -> close()));
        } else {
            addDrawableChild(button("Назад", center - 105, height - 48, () -> page = "home"));
            if ("settings".equals(page)) {
                addDrawableChild(button("Помощник: " + onOff(CreeperConfig.assistantEnabled),
                        center - 105, top, () -> {
                            CreeperConfig.assistantEnabled = !CreeperConfig.assistantEnabled;
                            CreeperConfig.save();
                            init();
                        }));
                addDrawableChild(button("Экспериментальные пункты: " + onOff(CreeperConfig.showExperimental),
                        center - 105, top + 30, () -> {
                            CreeperConfig.showExperimental = !CreeperConfig.showExperimental;
                            CreeperConfig.save();
                            init();
                        }));
            }
        }
    }

    private ButtonWidget button(String label, int x, int y, Runnable action) {
        return ButtonWidget.builder(Text.literal(label), b -> {
            action.run();
            if (client != null && client.currentScreen == this) init();
        }).dimensions(x, y, 210, 22).build();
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
        context.fill(left, top, left + panelWidth, top + 220, 0xEE171321);
        context.fill(left, top, left + panelWidth, top + 2, 0xFF9B5CFF);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal("CreeperMOD"),
                width / 2, top + 14, 0xFFFFFFFF);

        String subtitle = switch (page) {
            case "functions" -> "Функции оптимизации";
            case "settings" -> "Настройки";
            case "assistant" -> "Крипер-помощник";
            default -> "Лёгкая оптимизация Minecraft";
        };
        context.drawCenteredTextWithShadow(textRenderer, Text.literal(subtitle),
                width / 2, top + 34, 0xFFBDA5E8);

        if ("functions".equals(page)) {
            drawLine(context, "• Умное ограничение лишних эффектов", top + 70);
            drawLine(context, "• Кэширование движущихся блоков — в разработке", top + 92);
            drawLine(context, "• Проверка видимости мобов — в разработке", top + 114);
            drawLine(context, "• Адаптивный туман — в разработке", top + 136);
            drawLine(context, "Пункты с пометкой «в разработке» пока не меняют игру.", top + 174);
        } else if ("assistant".equals(page)) {
            drawLine(context, "Привет! Я крипер-помощник CreeperMOD.", top + 76);
            drawLine(context, "Буду показывать полезные подсказки.", top + 98);
            drawLine(context, "Подсказки не управляют персонажем.", top + 120);
        } else if ("settings".equals(page)) {
            drawLine(context, "Изменения сохраняются в config/creepermod.properties.", top + 88);
            drawLine(context, "Графические настройки Minecraft не сбрасываются.", top + 110);
        } else {
            drawLine(context, "Открой раздел «Функции», чтобы посмотреть модули.", top + 82);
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
