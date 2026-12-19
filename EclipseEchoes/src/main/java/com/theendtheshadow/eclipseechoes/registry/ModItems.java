package com.theendtheshadow.eclipseechoes.registry;

import com.theendtheshadow.eclipseechoes.EclipseEchoes;
import com.theendtheshadow.eclipseechoes.item.EclipseResonatorItem;
import com.theendtheshadow.eclipseechoes.item.RelicSummonerItem;
import com.theendtheshadow.eclipseechoes.item.SummoningSigilItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, EclipseEchoes.MOD_ID);

    public static final RegistryObject<Item> SHADOW_ORE_ITEM = ITEMS.register("shadow_ore", () -> new BlockItem(ModBlocks.SHADOW_ORE.get(), new Item.Properties()));
    public static final RegistryObject<Item> DEEP_SHADOW_ORE_ITEM = ITEMS.register("deep_shadow_ore", () -> new BlockItem(ModBlocks.DEEP_SHADOW_ORE.get(), new Item.Properties()));
    public static final RegistryObject<Item> ECLIPSE_ALTAR_ITEM = ITEMS.register("eclipse_altar", () -> new BlockItem(ModBlocks.ECLIPSE_ALTAR.get(), new Item.Properties()));
    public static final RegistryObject<Item> SHADOW_BRICKS_ITEM = ITEMS.register("shadow_bricks", () -> new BlockItem(ModBlocks.SHADOW_BRICKS.get(), new Item.Properties()));
    public static final RegistryObject<Item> SHADOW_INGOT = ITEMS.register("shadow_ingot", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> SHADOW_DUST = ITEMS.register("shadow_dust", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ECHO_SHARD = ITEMS.register("echo_shard", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> VOID_HEART = ITEMS.register("void_heart", () -> new Item(new Item.Properties().fireResistant()));
    public static final RegistryObject<Item> ECLIPSE_RESONATOR = ITEMS.register("eclipse_resonator", () -> new EclipseResonatorItem(new Item.Properties().stacksTo(16)));
    public static final RegistryObject<Item> RELIC_SUMMONER = ITEMS.register("relic_summoner", () -> new RelicSummonerItem(new Item.Properties().stacksTo(1).fireResistant()));
    public static final RegistryObject<Item> DUSK_EDGE = ITEMS.register("dusk_edge", () -> new SwordItem(Tiers.DIAMOND, 4, -2.4F, new Item.Properties().fireResistant()));
    public static final RegistryObject<Item> SHADOW_WALKER_SPAWN_EGG = ITEMS.register("shadow_walker_spawn_egg", () ->
            new ForgeSpawnEggItem(ModEntities.SHADOW_WALKER, 0x171323, 0x7050A8, new Item.Properties()));
    public static final RegistryObject<Item> SUMMONING_SIGIL = ITEMS.register("summoning_sigil", () -> new SummoningSigilItem(new Item.Properties().stacksTo(16).fireResistant()));

    private ModItems() {}
}
