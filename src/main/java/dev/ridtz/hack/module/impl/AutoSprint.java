package dev.ridtz.hack.module.impl;

import dev.ridtz.hack.module.Module;

public class AutoSprint extends Module {
    public AutoSprint() { super("AutoSprint", "Corre solito"); }

    @Override
    public void onTick() {
        var p = mc.player;
        if (mc.options.keyUp.isDown() && !p.isShiftKeyDown() && !p.horizontalCollision
                && p.getFoodData().getFoodLevel() > 6) {
            p.setSprinting(true);
        }
    }
}
