package dev.debilik.module.impl;

import dev.debilik.gui.Theme;
import dev.debilik.module.Module;
import dev.debilik.module.ModuleManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;

import java.util.List;

public class ArrayListHud extends Module {
    public ArrayListHud() {
        super("ArrayList", "Список активных модулей", Category.HUD, false);
        setEnabled(true);
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc, float delta) {
        Font f = mc.font;
        ModuleManager.rebuildListed(f);
        List<Module> list = ModuleManager.LISTED;

        int sw = g.guiWidth();
        int y = 4;
        int idx = 0;
        for (int i = 0, n = list.size(); i < n; i++) {
            Module m = list.get(i);
            if (m.anim <= 0.01f) continue;

            int tw = f.width(m.name);
            int w = tw + 8;
            int h = 12;
            // выезд справа
            int x = sw - 4 - Math.round(w * m.anim);

            g.fill(x, y, x + w, y + h, 0x90101018);
            g.fill(x + w, y, x + w + 2, y + h, Theme.accent(idx * 0.1f));
            g.drawString(f, m.name, x + 4, y + 2, Theme.accent(idx * 0.1f), true);

            y += Math.round(h * m.anim);
            idx++;
        }
    }
}
