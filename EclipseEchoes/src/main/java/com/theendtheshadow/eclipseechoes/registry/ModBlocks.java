package com.theendtheshadow.eclipseechoes.registry;

import com.theendtheshadow.eclipseechoes.EclipseEchoes;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, EclipseEchoes.MOD_ID);

    public static final RegistryObject<Block> SHADOW_ORE = BLOCKS.register("shadow_ore", () ->
            new DropExperienceBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK)
                    .strength(3.0F, 3.0F).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE), UniformInt.of(2, 5)));
    public static final RegistryObject<Block> DEEP_SHADOW_ORE = BLOCKS.register("deep_shadow_ore", () ->
            new DropExperienceBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK)
                    .strength(5.0F, 6.0F).requiresCorrectToolForDrops().sound(SoundType.ANCIENT_DEBRIS), UniformInt.of(4, 8)));
    public static final RegistryObject<Block> ECLIPSE_ALTAR = BLOCKS.register("eclipse_altar", () ->
            new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE).strength(4.0F, 8.0F)
                    .requiresCorrectToolForDrops().lightLevel(state -> 5)));
    public static final RegistryObject<Block> SHADOW_BRICKS = BLOCKS.register("shadow_bricks", () ->
            new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).strength(3.5F, 6.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)));

    private ModBlocks() {}
}
