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
            BlockPos basePos = player.blockPosition().relative(player.getDirection(), 4);
            var boss = ModEntities.NO_MOON_LORD.get().create(serverLevel);
            if (boss != null) {
                // Search nearby positions; consume the sigil only after successful spawn.
                BlockPos[] candidates = new BlockPos[] {
                        basePos, basePos.above(), basePos.north(), basePos.south(),
                        basePos.east(), basePos.west(), basePos.above(2)
                };
                for (BlockPos spawnPos : candidates) {
                    boss.moveTo(spawnPos.getX() + 0.5D, spawnPos.getY(), spawnPos.getZ() + 0.5D,
                            player.getYRot(), 0.0F);
                    if (serverLevel.noCollision(boss) && serverLevel.addFreshEntity(boss)) {
                        if (!player.getAbilities().instabuild) stack.shrink(1);
                        break;
                    }
                }
            }
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }
}
