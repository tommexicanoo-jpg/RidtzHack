package dev.ridtz.hack.module.impl;

import dev.ridtz.hack.module.Module;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;

public class NoFall extends Module {
    public NoFall() { super("NoFall", "Sin daño de caída"); }

    @Override
    public void onTick() {
        var p = mc.player;
        if (p.fallDistance > 2.0F && !p.onGround() && !p.isFallFlying()) {
            // le dice al server "ya toqué el piso" (onGround = true)
            p.connection.send(new ServerboundMovePlayerPacket.StatusOnly(true, p.horizontalCollision));
        }
    }
}
