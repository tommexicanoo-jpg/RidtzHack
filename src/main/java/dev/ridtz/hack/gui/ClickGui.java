package dev.ridtz.hack.gui;

import dev.ridtz.hack.RidtzHack;
import dev.ridtz.hack.module.Module;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

import java.util.List;

public class ClickGui extends Screen {
    private static final int W = 190, HEADER = 28, ROW = 20, PAD = 6;

    public ClickGui() { super(Component.literal("RIDTZHACK")); }

    private List<Module> mods() { return RidtzHack.modules.all; }
    private int left() { return (width - W) / 2; }
    private int top() { return (height - panelHeight()) / 2; }
    private int panelHeight() { return HEADER + mods().size() * ROW + PAD * 2 + 14; }

    @Override
    public void render(GuiGraphics g, int mx, int my, float delta) {
        g.fill(0, 0, width, height, 0x66FF9FCF); // fondo rosita transparente

        int x = left(), y = top(), h = panelHeight();
        Theme.round(g, x - 2, y - 2, W + 4, h + 4, Theme.PINK_DARK); // borde
        Theme.round(g, x, y, W, h, Theme.PINK_BG);

        // header con degradado
        g.fillGradient(x + 1, y, x + W - 1, y + HEADER, 0xFFFF9AD0, 0xFFFF5FAE);
        String title = "♥ " + RidtzHack.NAME + " ♥";
        g.drawString(font, title, x + (W - font.width(title)) / 2, y + 10, 0xFFFFFFFF, true);

        String hover = null;
        int ry = y + HEADER + PAD;
        for (Module m : mods()) {
            boolean over = mx >= x + PAD && mx <= x + W - PAD && my >= ry && my < ry + ROW - 2;
            int bg = m.isEnabled() ? (over ? Theme.PINK_DARK : Theme.PINK)
                                   : (over ? 0xFFFFC2E0 : Theme.PINK_LIGHT);
            Theme.round(g, x + PAD, ry, W - PAD * 2, ROW - 2, bg);
            int fg = m.isEnabled() ? 0xFFFFFFFF : Theme.TEXT_DARK;
            g.drawString(font, m.name, x + PAD + 6, ry + 5, fg, false);
            String st = m.isEnabled() ? "ON" : "OFF";
            g.drawString(font, st, x + W - PAD - 6 - font.width(st), ry + 5, fg, false);
            if (over) hover = m.description;
            ry += ROW;
        }

        String tip = hover != null ? hover : "RightShift para cerrar";
        g.drawString(font, tip, x + (W - font.width(tip)) / 2, y + h - 14, Theme.TEXT_DARK, false);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (event.button() == 0) {
            int x = left();
            int ry = top() + HEADER + PAD;
            for (Module m : mods()) {
                if (event.x() >= x + PAD && event.x() <= x + W - PAD
                        && event.y() >= ry && event.y() < ry + ROW - 2) {
                    m.toggle();
                    return true;
                }
                ry += ROW;
            }
        }
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        if (event.key() == GLFW.GLFW_KEY_RIGHT_SHIFT) { onClose(); return true; }
        return super.keyPressed(event);
    }

    @Override
    public boolean isPauseScreen() { return false; }
}
