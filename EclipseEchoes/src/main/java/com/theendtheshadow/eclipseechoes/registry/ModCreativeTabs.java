package com.theendtheshadow.eclipseechoes.registry;

import com.theendtheshadow.eclipseechoes.EclipseEchoes;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public final class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, EclipseEchoes.MOD_ID);

    public static final RegistryObject<CreativeModeTab> MAIN = TABS.register("main", () ->
            CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.eclipseechoes.main"))
                    .icon(() -> new ItemStack(ModItems.DUSK_EDGE.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(ModBlocks.SHADOW_ORE.get());
                        output.accept(ModBlocks.DEEP_SHADOW_ORE.get());
                        output.accept(ModBlocks.ECLIPSE_ALTAR.get());
                        output.accept(ModBlocks.SHADOW_BRICKS.get());
                        output.accept(ModItems.SHADOW_INGOT.get());
                        output.accept(ModItems.SHADOW_DUST.get());
                        output.accept(ModItems.ECHO_SHARD.get());
                        output.accept(ModItems.VOID_HEART.get());
                        output.accept(ModItems.ECLIPSE_RESONATOR.get());
                        output.accept(ModItems.RELIC_SUMMONER.get());
                        output.accept(ModItems.DUSK_EDGE.get());
                        output.accept(ModItems.SHADOW_WALKER_SPAWN_EGG.get());
                        output.accept(ModItems.SUMMONING_SIGIL.get());
                    })
                    .build());

    private ModCreativeTabs() {}
}
