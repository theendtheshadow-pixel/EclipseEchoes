package com.theendtheshadow.eclipseechoes.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;

public class ShadowWalker extends Monster {
    public ShadowWalker(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        this.xpReward = 12;
    }
}
