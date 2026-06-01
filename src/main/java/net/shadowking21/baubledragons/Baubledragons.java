package net.shadowking21.baubledragons;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(Baubledragons.MODID)
public class Baubledragons {

    public static final String MODID = "baubledragons";


    public Baubledragons() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

    }

}
