package dev.debilik.module;

import dev.debilik.module.impl.*;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class ModuleManager {
    public static final List<Module> ALL = new ArrayList<>();
    /** Кэш списка для ArrayList (пересортировывается только при изменении). */
    public static final List<Module> LISTED = new ArrayList<>();

    private static boolean dirty = true;

    private ModuleManager() {}

    public static void init() {
        ALL.clear();
        // Movement
        add(new AutoSprint());
        // Render
        add(new Fullbright());
        // HUD
        add(new Watermark());
        add(new ArrayListHud());
        add(new InfoHud());
        add(new Keystrokes());
    }

    private static void add(Module m) { ALL.add(m); }

    public static void markDirty() { dirty = true; }

    public static void tick(Minecraft mc) {
        for (int i = 0, n = ALL.size(); i < n; i++) {
            Module m = ALL.get(i);
            if (m.enabled) m.onTick(mc);
        }
    }

    /** Пересобирает отсортированный список (по ширине названия), только если что-то менялось. */
    public static void rebuildListed(Font font) {
        if (!dirty) return;
        dirty = false;
        LISTED.clear();
        for (Module m : ALL) if (m.listed) LISTED.add(m);
        LISTED.sort(Comparator.comparingInt((Module m) -> font.width(m.name)).reversed());
    }
}
