package dev.debilik.gui;

import net.minecraft.client.gui.GuiGraphics;

/** Цвета и мелкие помощники рисования. */
public final class Theme {
    private static final int C1 = 0xB07CFF; // фиолетовый
    private static final int C2 = 0xFF7CC8; // розовый

    private Theme() {}

    /** Плавный двухцветный градиент, который медленно «течёт» по времени. */
    public static int accent(float offset) {
        float t = (float) (Math.sin(System.currentTimeMillis() / 900.0 + offset * 6.0) * 0.5 + 0.5);
        return 0xFF000000 | lerp(C1, C2, t);
    }

    public static int lerp(int a, int b, float t) {
        int r = (int) (((a >> 16) & 0xFF) + ((((b >> 16) & 0xFF) - ((a >> 16) & 0xFF)) * t));
        int gr = (int) (((a >> 8) & 0xFF) + ((((b >> 8) & 0xFF) - ((a >> 8) & 0xFF)) * t));
        int bl = (int) ((a & 0xFF) + (((b & 0xFF) - (a & 0xFF)) * t));
        return (r << 16) | (gr << 8) | bl;
    }

    /** Прямоугольник со срезанными углами (дёшево имитирует скругление). */
    public static void panel(GuiGraphics g, int x, int y, int w, int h, int color) {
        g.fill(x + 1, y, x + w - 1, y + h, color);
        g.fill(x, y + 1, x + w, y + h - 1, color);
    }
}
