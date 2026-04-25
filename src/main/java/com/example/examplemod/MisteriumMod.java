package com.example.examplemod;

import net.minecraftforge.fml.common.Mod;
import software.bernie.geckolib.GeckoLib;

@Mod(MisteriumMod.MODID)
public class MisteriumMod {
    public static final String MODID = "misterium";

    public MisteriumMod() {
        GeckoLib.initialize();
    }
}