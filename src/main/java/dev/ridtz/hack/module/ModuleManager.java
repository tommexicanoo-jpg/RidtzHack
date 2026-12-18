package dev.ridtz.hack.module;

import dev.ridtz.hack.module.impl.*;
import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
    public final List<Module> all = new ArrayList<>();

    public ModuleManager() {
        all.add(new Freecam());
        all.add(new AirJump());
        all.add(new NoFall());
        all.add(new Fly());
        all.add(new Fullbright());
        all.add(new AutoSprint());
    }

    public void tick() {
        for (Module m : all) if (m.isEnabled()) m.onTick();
    }
}
