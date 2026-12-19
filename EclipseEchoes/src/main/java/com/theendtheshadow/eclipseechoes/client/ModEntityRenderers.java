package com.theendtheshadow.eclipseechoes.client;

import com.theendtheshadow.eclipseechoes.EclipseEchoes;
import com.theendtheshadow.eclipseechoes.entity.NoMoonLord;
import com.theendtheshadow.eclipseechoes.entity.ShadowWalker;
import com.theendtheshadow.eclipseechoes.registry.ModEntities;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import com.mojang.blaze3d.vertex.PoseStack;

@Mod.EventBusSubscriber(modid = EclipseEchoes.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ModEntityRenderers {
    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(ShadowWalkerModel.LAYER_LOCATION, ShadowWalkerModel::createBodyLayer);
        event.registerLayerDefinition(NoMoonLordModel.LAYER_LOCATION, NoMoonLordModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.SHADOW_WALKER.get(), ShadowWalkerRenderer::new);
        event.registerEntityRenderer(ModEntities.NO_MOON_LORD.get(), NoMoonLordRenderer::new);
    }

    private static class ShadowWalkerRenderer extends MobRenderer<ShadowWalker, ShadowWalkerModel> {
        ShadowWalkerRenderer(EntityRendererProvider.Context context) {
            super(context, new ShadowWalkerModel(context.bakeLayer(ShadowWalkerModel.LAYER_LOCATION)), 0.45F);
        }
        @Override public ResourceLocation getTextureLocation(ShadowWalker entity) {
            return new ResourceLocation(EclipseEchoes.MOD_ID, "textures/entity/shadow_walker.png");
        }
    }

    private static class NoMoonLordRenderer extends MobRenderer<NoMoonLord, NoMoonLordModel> {
        NoMoonLordRenderer(EntityRendererProvider.Context context) {
            super(context, new NoMoonLordModel(context.bakeLayer(NoMoonLordModel.LAYER_LOCATION)), 0.9F);
        }
        @Override public ResourceLocation getTextureLocation(NoMoonLord entity) {
            return new ResourceLocation(EclipseEchoes.MOD_ID, "textures/entity/no_moon_lord.png");
        }
        @Override protected void scale(NoMoonLord entity, PoseStack poseStack, float partialTick) {
            poseStack.scale(1.65F, 1.65F, 1.65F);
        }
    }

    private ModEntityRenderers() {}
}
