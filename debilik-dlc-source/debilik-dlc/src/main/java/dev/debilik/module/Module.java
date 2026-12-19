package dev.debilik.module;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public abstract class Module {
    public enum Category {
        MOVEMENT("Movement"), RENDER("Render"), HUD("HUD");
        public final String label;
        Category(String label) { this.label = label; }
    }

    public final String name;
    public final String description;
    public final Category category;
    /** Показывать ли модуль в списке активных справа сверху. */
    public final boolean listed;

    public boolean enabled;
    /** Плавная анимация 0..1 (используется в GUI и ArrayList). */
    public float anim;

    protected Module(String name, String description, Category category, boolean listed) {
        this.name = name;
        this.description = description;
        this.category = category;
        this.listed = listed;
    }

    public final void toggle() { setEnabled(!enabled); }

    public final void setEnabled(boolean value) {
        if (enabled == value) return;
        enabled = value;
        ModuleManager.markDirty();
        if (value) onEnable(); else onDisable();
    }

    public void onEnable() {}
    public void onDisable() {}
    public void onTick(Minecraft mc) {}
    /** Для HUD-модулей. */
    public void render(GuiGraphics g, Minecraft mc, float delta) {}

    public final void updateAnim() {
        float target = enabled ? 1f : 0f;
        anim += (target - anim) * 0.22f;
        if (Math.abs(target - anim) < 0.005f) anim = target;
    }
}
