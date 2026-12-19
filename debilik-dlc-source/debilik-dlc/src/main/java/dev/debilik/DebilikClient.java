package dev.debilik;

import dev.debilik.gui.ClickGui;
import dev.debilik.gui.Hud;
import dev.debilik.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

public class DebilikClient implements ClientModInitializer {
    public static final String NAME = "Debilik DLC";
    /** Клавиша открытия меню. */
    public static final int OPEN_KEY = GLFW.GLFW_KEY_RIGHT_SHIFT;

    private static boolean keyWasDown;

    @Override
    public void onInitializeClient() {
        ModuleManager.init();
        ClientTickEvents.END_CLIENT_TICK.register(DebilikClient::tick);
        HudRenderCallback.EVENT.register(Hud::render);
    }

    private static void tick(Minecraft mc) {
        // Клавиша меню (опрос GLFW напрямую, чтобы не зависеть от API KeyMapping)
        boolean down = GLFW.glfwGetKey(GLFW.glfwGetCurrentContext(), OPEN_KEY) == GLFW.GLFW_PRESS;
        if (down && !keyWasDown && mc.screen == null && mc.player != null) {
            mc.setScreen(new ClickGui());
        }
        keyWasDown = down;

        if (mc.player != null) {
            ModuleManager.tick(mc);
        }
    }
}
