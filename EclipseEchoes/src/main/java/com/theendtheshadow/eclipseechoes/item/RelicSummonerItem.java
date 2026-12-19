package com.theendtheshadow.eclipseechoes.item;

import com.theendtheshadow.eclipseechoes.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/** A relic compass that guides its holder toward the nearest Eclipse Altar. */
public class RelicSummonerItem extends Item {
    // Keep the search bounded to avoid excessive world/chunk reads on use.
    private static final int SEARCH_RADIUS = 24;

    public RelicSummonerItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide) {
            BlockPos origin = player.blockPosition();
            BlockPos target = findNearestAltar(level, origin);
            if (target == null) {
                player.displayClientMessage(Component.translatable("message.eclipseechoes.relic_summoner.none"), true);
            } else {
                Vec3 delta = Vec3.atCenterOf(target).subtract(player.position());
                double distance = delta.length();
                double yaw = Math.toDegrees(Math.atan2(delta.z, delta.x)) - 90.0;
                double relative = (yaw - player.getYRot()) % 360.0;
                if (relative < -180.0) relative += 360.0;
                if (relative >= 180.0) relative -= 360.0;
                String direction = relative >= -22.5 && relative < 22.5 ? "forward"
                        : relative >= 22.5 && relative < 67.5 ? "forward_right"
                        : relative >= 67.5 && relative < 112.5 ? "right"
                        : relative >= 112.5 && relative < 157.5 ? "back_right"
                        : relative >= 157.5 || relative < -157.5 ? "behind"
                        : relative >= -157.5 && relative < -112.5 ? "back_left"
                        : relative >= -112.5 && relative < -67.5 ? "left" : "forward_left";
                player.displayClientMessage(Component.translatable(
                        "message.eclipseechoes.relic_summoner.found",
                        Component.translatable("message.eclipseechoes.relic_summoner.direction." + direction),
                        Math.round(distance)), true);
                player.getCooldowns().addCooldown(this, 40);
            }
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }

    private BlockPos findNearestAltar(Level level, BlockPos origin) {
        BlockPos best = null;
        double bestDistance = (double) SEARCH_RADIUS * SEARCH_RADIUS;
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        for (int x = -SEARCH_RADIUS; x <= SEARCH_RADIUS; x++) {
            for (int y = -SEARCH_RADIUS; y <= SEARCH_RADIUS; y++) {
                for (int z = -SEARCH_RADIUS; z <= SEARCH_RADIUS; z++) {
                    double distance = (double) x * x + (double) y * y + (double) z * z;
                    if (distance > bestDistance) continue;
                    cursor.set(origin.getX() + x, origin.getY() + y, origin.getZ() + z);
                    if (level.getBlockState(cursor).is(ModBlocks.ECLIPSE_ALTAR.get())) {
                        best = cursor.immutable();
                        bestDistance = distance;
                    }
                }
            }
        }
        return best;
    }
}
