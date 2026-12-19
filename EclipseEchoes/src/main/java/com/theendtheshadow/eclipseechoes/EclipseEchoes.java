package com.theendtheshadow.eclipseechoes;

import com.theendtheshadow.eclipseechoes.registry.ModBlocks;
import com.theendtheshadow.eclipseechoes.registry.ModCreativeTabs;
import com.theendtheshadow.eclipseechoes.registry.ModEntities;
import com.theendtheshadow.eclipseechoes.registry.ModItems;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(EclipseEchoes.MOD_ID)
public class EclipseEchoes {
    public static final String MOD_ID = "eclipseechoes";

    public EclipseEchoes() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModBlocks.BLOCKS.register(modBus);
        ModItems.ITEMS.register(modBus);
        ModEntities.ENTITY_TYPES.register(modBus);
        ModCreativeTabs.TABS.register(modBus);
    }
}
