package dev.ridtz.hack.module.impl;

import dev.ridtz.hack.module.Module;
import net.minecraft.world.phys.Vec3;

public class Fly extends Module {
    private static final double SPEED = 0.8;

    public Fly() { super("Fly", "Vuela como en creativo"); }

    @Override
    public void onTick() {
        var p = mc.player;
        double y = 0;
        if (mc.options.keyJump.isDown()) y += SPEED;
        if (mc.options.keyShift.isDown()) y -= SPEED;

        double yaw = Math.toRadians(p.getYRot());
        double fwd = (mc.options.keyUp.isDown() ? 1 : 0) - (mc.options.keyDown.isDown() ? 1 : 0);
        double side = (mc.options.keyLeft.isDown() ? 1 : 0) - (mc.options.keyRight.isDown() ? 1 : 0);
        double x = (-Math.sin(yaw) * fwd + Math.cos(yaw) * side) * SPEED;
        double z = (Math.cos(yaw) * fwd + Math.sin(yaw) * side) * SPEED;

        p.setDeltaMovement(new Vec3(x, y, z));
        p.fallDistance = 0;
    }
}
