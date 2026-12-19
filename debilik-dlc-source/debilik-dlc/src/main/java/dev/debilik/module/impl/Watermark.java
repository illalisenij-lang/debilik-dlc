package dev.debilik.module.impl;

import dev.debilik.gui.Theme;
import dev.debilik.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;

public class Watermark extends Module {
    private static final String TITLE = "Debilik";
    private static final String SUB = "DLC";

    public Watermark() {
        super("Watermark", "Логотип клиента", Category.HUD, false);
        setEnabled(true);
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc, float delta) {
        Font f = mc.font;
        int x = 6, y = 6;
        int w = f.width(TITLE) + f.width(SUB) + 14;
        int h = 15;
        Theme.panel(g, x, y, w, h, 0xA0101018);
        g.fill(x + 1, y + h - 1, x + w - 1, y + h, Theme.accent(0f));

        int tx = x + 6;
        for (int i = 0; i < TITLE.length(); i++) {
            String ch = TITLE.substring(i, i + 1);
            g.drawString(f, ch, tx, y + 4, Theme.accent(i * 0.12f), true);
            tx += f.width(ch);
        }
        g.drawString(f, SUB, tx + 2, y + 4, 0xFFE8E8F0, true);
    }
}
