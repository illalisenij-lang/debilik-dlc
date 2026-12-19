package dev.debilik.module.impl;

import dev.debilik.gui.Theme;
import dev.debilik.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;

/** FPS + координаты внизу слева. Строки пересобираются только при изменении значений. */
public class InfoHud extends Module {
    private int lastFps = -1, lastX = Integer.MIN_VALUE, lastY, lastZ;
    private String fpsText = "", posText = "";

    public InfoHud() {
        super("Info", "FPS и координаты", Category.HUD, false);
        setEnabled(true);
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc, float delta) {
        if (mc.player == null) return;
        Font f = mc.font;

        int fps = mc.getFps();
        if (fps != lastFps) {
            lastFps = fps;
            fpsText = fps + " FPS";
        }
        int x = (int) Math.floor(mc.player.getX());
        int y = (int) Math.floor(mc.player.getY());
        int z = (int) Math.floor(mc.player.getZ());
        if (x != lastX || y != lastY || z != lastZ) {
            lastX = x; lastY = y; lastZ = z;
            posText = "XYZ " + x + " " + y + " " + z;
        }

        int h = 14;
        int bx = 6;
        int by = g.guiHeight() - 6 - h * 2 - 3;

        int w1 = f.width(fpsText) + 10;
        int w2 = f.width(posText) + 10;
        int w = Math.max(w1, w2);

        Theme.panel(g, bx, by, w, h, 0xA0101018);
        g.fill(bx, by + 2, bx + 2, by + h - 2, Theme.accent(0f));
        g.drawString(f, fpsText, bx + 6, by + 3, 0xFFE8E8F0, true);

        by += h + 3;
        Theme.panel(g, bx, by, w, h, 0xA0101018);
        g.fill(bx, by + 2, bx + 2, by + h - 2, Theme.accent(0.5f));
        g.drawString(f, posText, bx + 6, by + 3, 0xFFE8E8F0, true);
    }
}
