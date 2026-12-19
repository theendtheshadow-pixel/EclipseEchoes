package com.theendtheshadow.eclipseechoes.registry;

import com.theendtheshadow.eclipseechoes.EclipseEchoes;
import com.theendtheshadow.eclipseechoes.entity.NoMoonLord;
import com.theendtheshadow.eclipseechoes.entity.ShadowWalker;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, EclipseEchoes.MOD_ID);
    public static final RegistryObject<EntityType<ShadowWalker>> SHADOW_WALKER = ENTITY_TYPES.register("shadow_walker", () ->
            EntityType.Builder.of(ShadowWalker::new, MobCategory.MONSTER).sized(0.7F, 2.0F).clientTrackingRange(8).build("shadow_walker"));
    public static final RegistryObject<EntityType<NoMoonLord>> NO_MOON_LORD = ENTITY_TYPES.register("no_moon_lord", () ->
            EntityType.Builder.of(NoMoonLord::new, MobCategory.MONSTER).sized(1.4F, 3.2F).clientTrackingRange(10).build("no_moon_lord"));

    private ModEntities() {}
}
