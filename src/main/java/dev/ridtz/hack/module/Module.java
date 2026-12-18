package dev.ridtz.hack.module;

import net.minecraft.client.Minecraft;

public abstract class Module {
    public final String name;
    public final String description;
    protected final Minecraft mc = Minecraft.getInstance();
    private boolean enabled;

    protected Module(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public boolean isEnabled() { return enabled; }
    public void toggle() { setEnabled(!enabled); }

    public void setEnabled(boolean value) {
        if (value == enabled) return;
        enabled = value;
        if (value) onEnable(); else onDisable();
    }

    public void onEnable() {}
    public void onDisable() {}
    public void onTick() {}
}
