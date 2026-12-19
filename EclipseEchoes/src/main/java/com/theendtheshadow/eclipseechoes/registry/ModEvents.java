package com.theendtheshadow.eclipseechoes.registry;

import com.theendtheshadow.eclipseechoes.EclipseEchoes;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraftforge.common.ForgeMod;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = EclipseEchoes.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class ModEvents {
    private static AttributeSupplier.Builder createLivingMobAttributes(double maxHealth, double movementSpeed,
                                                                         double attackDamage, double followRange,
                                                                         double armor) {
        return AttributeSupplier.builder()
                .add(Attributes.MAX_HEALTH, maxHealth)
                .add(Attributes.MOVEMENT_SPEED, movementSpeed)
                .add(Attributes.ATTACK_DAMAGE, attackDamage)
                .add(Attributes.FOLLOW_RANGE, followRange)
                // Armor attributes are queried by vanilla damage calculation, including fire damage.
                .add(Attributes.ARMOR, armor)
                .add(Attributes.ARMOR_TOUGHNESS, 0.0D)
                // Forge adds these attributes to LivingEntity movement calculations.
                .add(ForgeMod.ENTITY_GRAVITY.get(), 0.08D)
                .add(ForgeMod.SWIM_SPEED.get(), 1.0D)
                .add(ForgeMod.STEP_HEIGHT_ADDITION.get(), 0.0D);
    }

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.SHADOW_WALKER.get(),
                createLivingMobAttributes(26.0D, 0.28D, 5.0D, 32.0D, 0.0D).build());
        event.put(ModEntities.NO_MOON_LORD.get(),
                createLivingMobAttributes(260.0D, 0.30D, 13.0D, 48.0D, 10.0D)
                        .add(Attributes.KNOCKBACK_RESISTANCE, 0.8D)
                        .build());
    }

    private ModEvents() {}
}
