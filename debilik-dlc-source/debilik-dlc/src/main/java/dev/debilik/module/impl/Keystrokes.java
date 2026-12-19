package dev.debilik.module.impl;

import dev.debilik.gui.Theme;
import dev.debilik.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class Keystrokes extends Module {
    private static final int S = 18, GAP = 2;

    public Keystrokes() {
        super("Keystrokes", "Показывает нажатые WASD", Category.HUD, false);
        setEnabled(true);
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc, float delta) {
        int cx = g.guiWidth() - 6 - (S * 3 + GAP * 2);
        int by = g.guiHeight() - 6 - (S * 2 + GAP);

        key(g, mc, "W", cx + S + GAP, by, mc.options.keyUp.isDown());
        key(g, mc, "A", cx, by + S + GAP, mc.options.keyLeft.isDown());
        key(g, mc, "S", cx + S + GAP, by + S + GAP, mc.options.keyDown.isDown());
        key(g, mc, "D", cx + (S + GAP) * 2, by + S + GAP, mc.options.keyRight.isDown());
    }

    private void key(GuiGraphics g, Minecraft mc, String label, int x, int y, boolean down) {
        int bg = down ? (Theme.accent(0f) & 0x00FFFFFF) | 0xC0000000 : 0x90101018;
        Theme.panel(g, x, y, S, S, bg);
        int tw = mc.font.width(label);
        g.drawString(mc.font, label, x + (S - tw) / 2, y + (S - 8) / 2, down ? 0xFF101018 : 0xFFE8E8F0, false);
    }
}
