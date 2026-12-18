package dev.ridtz.hack.gui;

import net.minecraft.client.gui.GuiGraphics;

public class Theme {
    public static final int PINK = 0xFFFF7BBF;
    public static final int PINK_DARK = 0xFFE0439A;
    public static final int PINK_LIGHT = 0xFFFFD6EA;
    public static final int PINK_BG = 0xF0FFE8F3;
    public static final int TEXT_DARK = 0xFF8A2B5C;

    /** rectángulo con esquinitas redondeadas (versión pobre XD) */
    public static void round(GuiGraphics g, int x, int y, int w, int h, int color) {
        g.fill(x + 1, y, x + w - 1, y + h, color);
        g.fill(x, y + 1, x + w, y + h - 1, color);
    }
}
