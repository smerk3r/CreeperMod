package ru.creeperoptimizer.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class CreeperOptimizerScreen extends Screen {
    public CreeperOptimizerScreen() { super(Text.literal("Creeper Optimizer")); }

    @Override
    protected void init() {
        clearChildren();
        int center = width / 2;
        int buttonWidth = Math.min(310, width - 36);
        int left = center - buttonWidth / 2;
        int top = Math.max(64, height / 2 - 62);

        addDrawableChild(toggleButton("Уменьшение частиц", CreeperOptimizerConfig.reducedParticles,
                left, top, buttonWidth, () -> CreeperOptimizerConfig.reducedParticles = !CreeperOptimizerConfig.reducedParticles));
        addDrawableChild(toggleButton("Дальность отображения сущностей", CreeperOptimizerConfig.entityDistance,
                left, top + 30, buttonWidth, () -> CreeperOptimizerConfig.entityDistance = !CreeperOptimizerConfig.entityDistance));
        addDrawableChild(toggleButton("Экономия FPS в фоне", CreeperOptimizerConfig.dynamicFps,
                left, top + 60, buttonWidth, () -> CreeperOptimizerConfig.dynamicFps = !CreeperOptimizerConfig.dynamicFps));
        addDrawableChild(ButtonWidget.builder(Text.literal("Сохранить и закрыть"), button -> {
            CreeperOptimizerConfig.save();
            close();
        }).dimensions(left, top + 100, buttonWidth, 22).build());
    }

    private ButtonWidget toggleButton(String label, boolean enabled, int x, int y, int buttonWidth, Runnable toggle) {
        return ButtonWidget.builder(Text.literal(label + "  [" + (enabled ? "ВКЛ" : "ВЫКЛ") + "]"), button -> {
            toggle.run();
            CreeperOptimizerConfig.save();
            if (client != null && client.currentScreen == this) init();
        }).dimensions(x, y, buttonWidth, 22).build();
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        int panelWidth = Math.min(430, width - 24);
        int panelHeight = 230;
        int left = (width - panelWidth) / 2;
        int top = (height - panelHeight) / 2;
        context.fill(left, top, left + panelWidth, top + panelHeight, 0xEE101A13);
        context.fill(left, top, left + panelWidth, top + 3, 0xFF55D66B);
        context.fill(left, top + panelHeight - 2, left + panelWidth, top + panelHeight, 0xFF287A3A);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal("CREEPER OPTIMIZER"), width / 2, top + 15, 0xFF75F58A);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal("Лёгкие настройки производительности"), width / 2, top + 33, 0xFFD4E8D7);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal("Частицы: минимальный режим"), width / 2, top + 164, 0xFFB7CDBA);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal("Сущности: уменьшенная дальность"), width / 2, top + 178, 0xFFB7CDBA);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal("В фоне: ограничение до 30 FPS"), width / 2, top + 192, 0xFFB7CDBA);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() { return false; }
}
