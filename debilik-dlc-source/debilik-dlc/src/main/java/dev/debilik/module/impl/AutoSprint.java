package dev.debilik.module.impl;

import dev.debilik.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;

public class AutoSprint extends Module {
    public AutoSprint() {
        super("AutoSprint", "Автоматически бежит, пока зажато W", Category.MOVEMENT, true);
        setEnabled(true);
    }

    @Override
    public void onTick(Minecraft mc) {
        LocalPlayer p = mc.player;
        if (p == null) return;
        if (mc.options.keyUp.isDown()
                && !p.horizontalCollision
                && !p.isUsingItem()
                && !p.isShiftKeyDown()
                && p.getFoodData().getFoodLevel() > 6) {
            p.setSprinting(true);
        }
    }
}
