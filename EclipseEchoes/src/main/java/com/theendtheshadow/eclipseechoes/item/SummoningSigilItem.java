package com.theendtheshadow.eclipseechoes.item;

import com.theendtheshadow.eclipseechoes.registry.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class SummoningSigilItem extends Item {
    public SummoningSigilItem(Properties properties) { super(properties); }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide && level instanceof ServerLevel serverLevel) {
            BlockPos spawnPos = player.blockPosition().relative(player.getDirection(), 4);
            var boss = ModEntities.NO_MOON_LORD.get().create(serverLevel);
            if (boss != null) {
                boss.moveTo(spawnPos, player.getYRot(), 0.0F);
                if (serverLevel.addFreshEntity(boss) && !player.getAbilities().instabuild) stack.shrink(1);
            }
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }
}
