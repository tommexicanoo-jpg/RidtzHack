package dev.ridtz.hack;

import com.mojang.blaze3d.platform.InputConstants;
import dev.ridtz.hack.gui.ClickGui;
import dev.ridtz.hack.gui.Hud;
import dev.ridtz.hack.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

public class RidtzHack implements ClientModInitializer {
    public static final String NAME = "RIDTZHACK";
    public static ModuleManager modules;
    private boolean wasDown = false;

    @Override
    public void onInitializeClient() {
        modules = new ModuleManager();
        Hud.register();

        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            // RightShift abre el menú
            boolean down = InputConstants.isKeyDown(mc.getWindow(), GLFW.GLFW_KEY_RIGHT_SHIFT);
            if (down && !wasDown && mc.screen == null && mc.player != null) {
                mc.setScreen(new ClickGui());
            }
            wasDown = down;

            if (mc.player != null && mc.level != null) modules.tick();
        });
    }
}
