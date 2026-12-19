package com.theendtheshadow.eclipseechoes.entity;

import com.theendtheshadow.eclipseechoes.registry.ModEntities;
import com.theendtheshadow.eclipseechoes.registry.ModItems;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;

public class NoMoonLord extends Monster {
    private int combatPhase = 1;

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
        if (this.level().isClientSide || this.isDeadOrDying() || !(this.level() instanceof ServerLevel serverLevel)) return;

        float healthRatio = this.getHealth() / this.getMaxHealth();
        int nextPhase = healthRatio <= 0.35F ? 3 : healthRatio <= 0.70F ? 2 : 1;
        if (nextPhase != this.combatPhase) {
            this.combatPhase = nextPhase;
            double attackDamage = nextPhase == 3 ? 20.0D : nextPhase == 2 ? 16.0D : 13.0D;
            this.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(attackDamage);
            serverLevel.sendParticles(ParticleTypes.SOUL_FIRE_FLAME, this.getX(), this.getY() + 1.5D,
                    this.getZ(), 48, 1.2D, 1.0D, 1.2D, 0.06D);
            serverLevel.playSound(null, this.blockPosition(), SoundEvents.WITHER_SPAWN,
                    SoundSource.HOSTILE, 0.8F, nextPhase == 3 ? 0.65F : 0.85F);
        }

        int pulseInterval = this.combatPhase == 3 ? 100 : this.combatPhase == 2 ? 140 : 200;
        double pulseRadius = this.combatPhase == 3 ? 12.0D : this.combatPhase == 2 ? 10.0D : 8.0D;
        float pulseDamage = this.combatPhase == 3 ? 8.0F : this.combatPhase == 2 ? 6.0F : 4.0F;
        if (this.tickCount % pulseInterval == 0) {
            for (Player player : this.level().getEntitiesOfClass(Player.class,
                    this.getBoundingBox().inflate(pulseRadius),
                    target -> target.isAlive() && !target.getAbilities().instabuild && !target.isSpectator()
                            && this.hasLineOfSight(target))) {
                if (this.distanceToSqr(player) <= pulseRadius * pulseRadius) {
                    player.addEffect(new MobEffectInstance(MobEffects.DARKNESS, this.combatPhase == 3 ? 120 : 80, 0));
                    if (this.combatPhase >= 2) {
                        player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 0));
                    }
                    player.hurt(this.damageSources().mobAttack(this), pulseDamage);
                }
            }
        }

        // In phase two and three, periodically call reinforcements. Keep a hard
        // local cap to prevent uncontrolled entity accumulation.
        if (this.combatPhase >= 2 && this.tickCount % (this.combatPhase == 3 ? 240 : 360) == 0) {
            long nearbyWalkers = serverLevel.getEntitiesOfClass(
                    com.theendtheshadow.eclipseechoes.entity.ShadowWalker.class,
                    this.getBoundingBox().inflate(24.0D)).size();
            if (nearbyWalkers < (this.combatPhase == 3 ? 4 : 2)) {
                var walker = ModEntities.SHADOW_WALKER.get().create(serverLevel);
                if (walker != null) {
                    walker.moveTo(this.getX() + (this.random.nextDouble() - 0.5D) * 6.0D,
                            this.getY(), this.getZ() + (this.random.nextDouble() - 0.5D) * 6.0D,
                            this.getYRot(), 0.0F);
                    if (serverLevel.noCollision(walker)) serverLevel.addFreshEntity(walker);
                }
            }
        }
    }

    @Override
    protected void dropCustomDeathLoot(DamageSource source, int looting, boolean recentlyHit) {
        super.dropCustomDeathLoot(source, looting, recentlyHit);
        if (this.level() instanceof ServerLevel) {
            this.level().addFreshEntity(new ItemEntity(this.level(), getX(), getY(), getZ(),
                    new ItemStack(ModItems.VOID_HEART.get())));
        }
    }
}
