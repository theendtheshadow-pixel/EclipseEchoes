package com.theendtheshadow.eclipseechoes.client;

import com.theendtheshadow.eclipseechoes.EclipseEchoes;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * Client-only title screen theme for Eclipse Echoes.
 * The vanilla menu widgets are left intact; only the background and title branding are themed.
 */
@Mod.EventBusSubscriber(modid = EclipseEchoes.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public final class TitleScreenTheme {
    private static final ResourceLocation BACKGROUND =
            new ResourceLocation(EclipseEchoes.MOD_ID, "textures/gui/title_background.png");

    @SubscribeEvent
    public static void renderTitleBackground(ScreenEvent.BackgroundRendered event) {
        if (!(event.getScreen() instanceof TitleScreen)) return;
        var graphics = event.getGuiGraphics();
        graphics.blit(BACKGROUND, 0, 0, 0, 0,
                event.getScreen().width, event.getScreen().height, 128, 72);
    }

    @SubscribeEvent
    public static void renderTitleBranding(ScreenEvent.Render.Post event) {
        if (!(event.getScreen() instanceof TitleScreen)) return;
        var graphics = event.getGuiGraphics();
        int centerX = event.getScreen().width / 2;
        int titleY = event.getScreen().height / 4 - 28;
        // Cover the original logo's center area with a translucent eclipse-toned panel.
        graphics.fill(centerX - 142, titleY - 8, centerX + 142, titleY + 42, 0xA5100825);
        graphics.drawCenteredString(event.getScreen().getMinecraft().font,
                Component.literal("影蚀回响"), centerX, titleY, 0xFFD9A3FF);
        graphics.drawCenteredString(event.getScreen().getMinecraft().font,
                Component.literal("ECLIPSE ECHOES"), centerX, titleY + 20, 0xFFB58BFF);
    }

    private TitleScreenTheme() {}
}
