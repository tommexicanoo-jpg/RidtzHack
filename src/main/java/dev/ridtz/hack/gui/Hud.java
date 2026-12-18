package dev.ridtz.hack.gui;

import dev.ridtz.hack.RidtzHack;
import dev.ridtz.hack.module.Module;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.Identifier;

import java.util.Comparator;
import java.util.List;

public class Hud {
    public static void register() {
        HudElementRegistry.attachElementAfter(
                VanillaHudElements.MISC_OVERLAYS,
                Identifier.fromNamespaceAndPath("ridtzhack", "hud"),
                (graphics, tickCounter) -> draw(graphics));
    }

    private static void draw(GuiGraphics g) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.options.hideGui || mc.player == null) return;

        // marca de agua
        String wm = "♥ " + RidtzHack.NAME + " ♥";
        int w = mc.font.width(wm);
        Theme.round(g, 4, 4, w + 10, 16, Theme.PINK_DARK);
        Theme.round(g, 5, 5, w + 8, 14, Theme.PINK);
        g.drawString(mc.font, wm, 9, 8, 0xFFFFFFFF, true);

        // lista de módulos activos (derecha)
        List<Module> on = RidtzHack.modules.all.stream()
                .filter(Module::isEnabled)
                .sorted(Comparator.comparingInt((Module m) -> -mc.font.width(m.name)))
                .toList();
        int y = 4;
        for (Module m : on) {
            int mw = mc.font.width(m.name);
            int x = g.guiWidth() - mw - 12;
            Theme.round(g, x, y, mw + 8, 12, 0xAAFFB3DA);
            g.fill(g.guiWidth() - 3, y, g.guiWidth(), y + 12, Theme.PINK_DARK);
            g.drawString(mc.font, m.name, x + 4, y + 2, 0xFFFFFFFF, true);
            y += 13;
        }
    }
}
