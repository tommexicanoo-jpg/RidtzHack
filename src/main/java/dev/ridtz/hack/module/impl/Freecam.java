package dev.ridtz.hack.module.impl;

import dev.ridtz.hack.module.Module;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.world.phys.Vec3;

public class Freecam extends Module {
    private static final double SPEED = 0.9;
    private RemotePlayer cam;
    private Vec3 anchor;

    public Freecam() { super("Freecam", "Cámara libre, tu cuerpo se queda quietito"); }

    @Override
    public void onEnable() {
        if (mc.player == null || mc.level == null) { setEnabled(false); return; }
        anchor = mc.player.position();
        cam = new RemotePlayer(mc.level, mc.player.getGameProfile());
        cam.copyPosition(mc.player);
        cam.setYRot(mc.player.getYRot());
        cam.setXRot(mc.player.getXRot());
        mc.setCameraEntity(cam);
    }

    @Override
    public void onDisable() {
        if (mc.player != null) mc.setCameraEntity(mc.player);
        cam = null;
    }

    @Override
    public void onTick() {
        if (cam == null) return;
        var p = mc.player;

        // el mouse mueve la vista del player -> la copiamos a la cámara
        cam.yRotO = cam.getYRot();
        cam.xRotO = cam.getXRot();
        cam.setYRot(p.getYRot());
        cam.setXRot(p.getXRot());

        double yaw = Math.toRadians(cam.getYRot());
        double pitch = Math.toRadians(cam.getXRot());
        double fwd = (mc.options.keyUp.isDown() ? 1 : 0) - (mc.options.keyDown.isDown() ? 1 : 0);
        double side = (mc.options.keyLeft.isDown() ? 1 : 0) - (mc.options.keyRight.isDown() ? 1 : 0);
        double up = (mc.options.keyJump.isDown() ? 1 : 0) - (mc.options.keyShift.isDown() ? 1 : 0);

        double cosP = Math.cos(pitch);
        double x = (-Math.sin(yaw) * cosP * fwd + Math.cos(yaw) * side) * SPEED;
        double y = (-Math.sin(pitch) * fwd + up) * SPEED;
        double z = (Math.cos(yaw) * cosP * fwd + Math.sin(yaw) * side) * SPEED;

        cam.setOldPosAndRot();
        cam.setPos(cam.getX() + x, cam.getY() + y, cam.getZ() + z);

        // tu cuerpo real se queda en su lugar
        p.setPos(anchor.x, anchor.y, anchor.z);
        p.setDeltaMovement(Vec3.ZERO);
    }
}
