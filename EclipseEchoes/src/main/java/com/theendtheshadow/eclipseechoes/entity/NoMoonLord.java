package com.theendtheshadow.eclipseechoes.entity;

import com.theendtheshadow.eclipseechoes.registry.ModItems;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.item.ItemEntity;

public class NoMoonLord extends Monster {
    private static final int ECLIPSE_PULSE_INTERVAL = 200;
    private static final double ECLIPSE_PULSE_RADIUS = 8.0D;

    public NoMoonLord(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        this.xpReward = 80;
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 0.9D, true));
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.65D));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 12.0F));
        this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide || this.isDeadOrDying()) return;
        if (this.tickCount % ECLIPSE_PULSE_INTERVAL != 0) return;

        // Periodic boss mechanic: a short-range eclipse pulse disrupts nearby
        // non-creative players. The effect and damage are server-authoritative.
        for (Player player : this.level().getEntitiesOfClass(Player.class,
                this.getBoundingBox().inflate(ECLIPSE_PULSE_RADIUS),
                target -> target.isAlive() && !target.getAbilities().instabuild && !target.isSpectator() && this.hasLineOfSight(target))) {
            if (this.distanceToSqr(player) <= ECLIPSE_PULSE_RADIUS * ECLIPSE_PULSE_RADIUS) {
                player.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 80, 0));
                player.hurt(this.damageSources().mobAttack(this), 4.0F);
            }
        }
    }

    @Override
    protected void dropCustomDeathLoot(DamageSource source, int looting, boolean recentlyHit) {
        super.dropCustomDeathLoot(source, looting, recentlyHit);
        if (this.level() instanceof ServerLevel) {
            this.level().addFreshEntity(new ItemEntity(this.level(), getX(), getY(), getZ(), new ItemStack(ModItems.VOID_HEART.get())));
        }
    }
}
