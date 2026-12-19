package com.theendtheshadow.eclipseechoes.item;

import com.theendtheshadow.eclipseechoes.registry.ModBlocks;
import com.theendtheshadow.eclipseechoes.registry.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class SummoningSigilItem extends Item {
    private static final int ALTAR_SEARCH_RADIUS = 8;
    private static final int BOSS_EXCLUSION_RADIUS = 64;

    public SummoningSigilItem(Properties properties) { super(properties); }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (level.isClientSide || !(level instanceof ServerLevel serverLevel)) {
            return InteractionResultHolder.sidedSuccess(stack, true);
        }

        BlockPos altarPos = findNearbyAltar(serverLevel, player.blockPosition());
        if (altarPos == null) {
            player.displayClientMessage(Component.translatable("message.eclipseechoes.summoning_sigil.no_altar"), true);
            serverLevel.playSound(null, player.blockPosition(), SoundEvents.ITEM_BREAK, SoundSource.PLAYERS, 0.5F, 0.7F);
            return InteractionResultHolder.fail(stack);
        }

        boolean bossAlreadyPresent = !serverLevel.getEntitiesOfClass(
                com.theendtheshadow.eclipseechoes.entity.NoMoonLord.class,
                player.getBoundingBox().inflate(BOSS_EXCLUSION_RADIUS)).isEmpty();
        if (bossAlreadyPresent) {
            player.displayClientMessage(Component.translatable("message.eclipseechoes.summoning_sigil.boss_present"), true);
            return InteractionResultHolder.fail(stack);
        }

        var boss = ModEntities.NO_MOON_LORD.get().create(serverLevel);
        if (boss == null) return InteractionResultHolder.fail(stack);

        BlockPos[] candidates = new BlockPos[] {
                altarPos.above(2), altarPos.above(3), altarPos.north().above(2),
                altarPos.south().above(2), altarPos.east().above(2), altarPos.west().above(2),
                altarPos.north(2).above(2), altarPos.south(2).above(2),
                altarPos.east(2).above(2), altarPos.west(2).above(2)
        };
        for (BlockPos spawnPos : candidates) {
            boss.moveTo(spawnPos.getX() + 0.5D, spawnPos.getY(), spawnPos.getZ() + 0.5D,
                    player.getYRot(), 0.0F);
            if (serverLevel.noCollision(boss) && serverLevel.addFreshEntity(boss)) {
                if (!player.getAbilities().instabuild) stack.shrink(1);
                serverLevel.playSound(null, altarPos, SoundEvents.WITHER_SPAWN, SoundSource.HOSTILE, 1.0F, 0.8F);
                player.displayClientMessage(Component.translatable("message.eclipseechoes.summoning_sigil.awakened"), true);
                return InteractionResultHolder.sidedSuccess(stack, false);
            }
        }

        player.displayClientMessage(Component.translatable("message.eclipseechoes.summoning_sigil.obstructed"), true);
        return InteractionResultHolder.fail(stack);
    }

    private static BlockPos findNearbyAltar(ServerLevel level, BlockPos origin) {
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        for (int x = -ALTAR_SEARCH_RADIUS; x <= ALTAR_SEARCH_RADIUS; x++) {
            for (int y = -ALTAR_SEARCH_RADIUS; y <= ALTAR_SEARCH_RADIUS; y++) {
                for (int z = -ALTAR_SEARCH_RADIUS; z <= ALTAR_SEARCH_RADIUS; z++) {
                    cursor.set(origin.getX() + x, origin.getY() + y, origin.getZ() + z);
                    if (level.getBlockState(cursor).is(ModBlocks.ECLIPSE_ALTAR.get())) {
                        return cursor.immutable();
                    }
                }
            }
        }
        return null;
    }
}
