package dev.debilik.gui;

import dev.debilik.DebilikClient;
import dev.debilik.module.Module;
import dev.debilik.module.ModuleManager;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * ClickGUI: по панели на категорию, клик по строке включает/выключает модуль.
 * Фон размывается ванильным блюром Screen (сила = Настройки → Спец. возможности → Размытие меню),
 * поверх него только лёгкое затемнение.
 */
public class ClickGui extends Screen {
    private static final int PANEL_W = 120, HEADER_H = 20, ROW_H = 18, GAP = 8;

    public ClickGui() {
        super(Component.literal(DebilikClient.NAME));
    }

    @Override
    public boolean isPauseScreen() { return false; }

    private int panelX(int index, int count) {
        int total = count * PANEL_W + (count - 1) * GAP;
        return (width - total) / 2 + index * (PANEL_W + GAP);
    }

    private List<Module> modulesOf(Module.Category c) {
        List<Module> out = new ArrayList<>();
        for (Module m : ModuleManager.ALL) if (m.category == c) out.add(m);
        return out;
    }

    @Override
    public void render(GuiGraphics g, int mx, int my, float delta) {
        super.render(g, mx, my, delta); // ванильный фон + блюр
        g.fill(0, 0, width, height, 0x30000010);

        Module.Category[] cats = Module.Category.values();
        String hovered = null;

        for (int c = 0; c < cats.length; c++) {
            List<Module> mods = modulesOf(cats[c]);
            int px = panelX(c, cats.length);
            int py = height / 2 - (HEADER_H + mods.size() * ROW_H) / 2;
            int ph = HEADER_H + mods.size() * ROW_H;

            Theme.panel(g, px, py, PANEL_W, ph, 0xC0101018);
            g.fill(px + 1, py + HEADER_H - 1, px + PANEL_W - 1, py + HEADER_H, Theme.accent(c * 0.3f));
            g.drawString(font, cats[c].label, px + 8, py + 6, Theme.accent(c * 0.3f), true);

            for (int i = 0; i < mods.size(); i++) {
                Module m = mods.get(i);
                int ry = py + HEADER_H + i * ROW_H;
                boolean over = mx >= px && mx < px + PANEL_W && my >= ry && my < ry + ROW_H;
                if (over) {
                    g.fill(px + 2, ry, px + PANEL_W - 2, ry + ROW_H, 0x30FFFFFF);
                    hovered = m.description;
                }
                m.updateAnim();
                g.drawString(font, m.name, px + 8, ry + 5, m.enabled ? 0xFFFFFFFF : 0xFF9090A0, true);

                // переключатель-«пилюля»
                int sx = px + PANEL_W - 28, sy = ry + 5;
                int track = Theme.lerp(0x3A3A48, Theme.accent(i * 0.2f) & 0xFFFFFF, m.anim);
                Theme.panel(g, sx, sy, 20, 8, 0xFF000000 | track);
                int kx = sx + 1 + Math.round(m.anim * 11);
                g.fill(kx, sy + 1, kx + 7, sy + 7, 0xFFFFFFFF);
            }
        }

        if (hovered != null) {
            int tw = font.width(hovered);
            int tx = (width - tw) / 2, ty = height - 28;
            Theme.panel(g, tx - 6, ty - 4, tw + 12, 16, 0xC0101018);
            g.drawString(font, hovered, tx, ty, 0xFFE8E8F0, true);
        }
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (event.button() == 0) {
            double mx = event.x(), my = event.y();
            Module.Category[] cats = Module.Category.values();
            for (int c = 0; c < cats.length; c++) {
                List<Module> mods = modulesOf(cats[c]);
                int px = panelX(c, cats.length);
                int py = height / 2 - (HEADER_H + mods.size() * ROW_H) / 2;
                for (int i = 0; i < mods.size(); i++) {
                    int ry = py + HEADER_H + i * ROW_H;
                    if (mx >= px && mx < px + PANEL_W && my >= ry && my < ry + ROW_H) {
                        mods.get(i).toggle();
                        return true;
                    }
                }
            }
        }
        return super.mouseClicked(event, doubleClick);
    }
}
