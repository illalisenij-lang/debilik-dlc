package dev.debilik.module.impl;

import dev.debilik.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

/**
 * Клиентский Fullbright через локальный эффект ночного зрения.
 * Эффект существует только на клиенте, сервер о нём не знает.
 */
public class Fullbright extends Module {
    public Fullbright() {
        super("Fullbright", "Полная яркость без освещения", Category.RENDER, true);
        setEnabled(true);
    }

    @Override
    public void onTick(Minecraft mc) {
        LocalPlayer p = mc.player;
        if (p == null) return;
        MobEffectInstance cur = p.getEffect(MobEffects.NIGHT_VISION);
        // Большая длительность, чтобы не было мигания в конце эффекта
        if (cur == null || cur.getDuration() < 100000) {
            p.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 1_000_000, 0, false, false, false));
        }
    }

    @Override
    public void onDisable() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player != null) mc.player.removeEffect(MobEffects.NIGHT_VISION);
    }
}
