package dev.ridtz.hack.module.impl;

import dev.ridtz.hack.module.Module;
import net.minecraft.world.phys.Vec3;

public class AirJump extends Module {
    private boolean wasDown;

    public AirJump() { super("AirJump", "Salta infinito en el aire ♥"); }

    @Override
    public void onTick() {
        var p = mc.player;
        boolean down = mc.options.keyJump.isDown();
        if (down && !wasDown && !p.onGround() && !p.isInWater() && !p.isInLava()) {
            Vec3 v = p.getDeltaMovement();
            p.setDeltaMovement(v.x, 0.42, v.z);
            p.fallDistance = 0;
        }
        wasDown = down;
    }
}
