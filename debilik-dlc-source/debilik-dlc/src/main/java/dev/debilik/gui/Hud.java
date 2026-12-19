package dev.debilik.gui;

import dev.debilik.module.Module;
import dev.debilik.module.ModuleManager;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public final class Hud {
    private Hud() {}

    public static void render(GuiGraphics g, DeltaTracker tracker) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.options.hideGui) return;

        float delta = tracker.getGameTimeDeltaPartialTick(false);
        var all = ModuleManager.ALL;
        for (int i = 0, n = all.size(); i < n; i++) {
            Module m = all.get(i);
            m.updateAnim();
            if (m.enabled && m.category == Module.Category.HUD) {
                m.render(g, mc, delta);
            }
        }
        // ArrayList и прочие "listed"-модули анимируются выше, сам список рисует ArrayListHud
    }
}
