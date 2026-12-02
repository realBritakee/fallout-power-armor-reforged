package com.britakee.powerarmor;

import com.britakee.powerarmor.registry.ModCreativeTabs;
import com.britakee.powerarmor.registry.ModItems;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(FalloutPowerArmor.MOD_ID)
public final class FalloutPowerArmor {
    public static final String MOD_ID = "fallout_power_armor";

    public FalloutPowerArmor() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.register(modBus);
        ModCreativeTabs.register(modBus);
    }
}
