package com.example.eternaljesus;

import java.util.Random;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;

/**
 * Вспышка случайной картинки + звук колокола при низком здоровье.
 * Поведение: здоровье <= 3.0 (1.5 сердца), одна из 5 картинок (jesus0..jesus4.png),
 * вспышка 500 мс с плавным затуханием, повтор не чаще раза в секунду.
 */
public final class JesusOverlay {
    /** Порог здоровья (в единицах здоровья, 2 = 1 сердце). */
    public static final float HEALTH_THRESHOLD = 3.0F;
    private static final int IMAGE_COUNT = 5;
    private static final long FLASH_DURATION_MS = 500L;
    private static final long COOLDOWN_MS = 1000L;

    private static final Identifier LAYER_ID = id("jesus_flash");
    private static final Identifier[] IMAGES = new Identifier[IMAGE_COUNT];

    // Звук не регистрируется в реестре (мод клиентский) — берётся из sounds.json
    private static final SoundEvent BELL = SoundEvent.createVariableRangeEvent(id("jesus_bell"));

    private static final Random RANDOM = new Random();
    private static Identifier currentImage;
    private static long flashStart = -1L;
    private static long lastFlash = -1L;

    static {
        for (int i = 0; i < IMAGE_COUNT; i++) {
            IMAGES[i] = id("textures/gui/jesus" + i + ".png");
        }
        currentImage = IMAGES[0];
    }

    private JesusOverlay() {}

    private static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(EternalJesus.MOD_ID, path);
    }

    // --- шина мода ---------------------------------------------------------

    public static void registerLayers(RegisterGuiLayersEvent event) {
        event.registerAboveAll(LAYER_ID, JesusOverlay::render);
    }

    // --- игровая шина ------------------------------------------------------

    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;

        if (mc.level == null || player == null) {
            return;
        }
        if (!player.isAlive() || player.isCreative() || player.isSpectator()) {
            return;
        }
        if (player.getHealth() > HEALTH_THRESHOLD) {
            return;
        }

        long now = System.currentTimeMillis();
        if (lastFlash != -1L && now - lastFlash <= COOLDOWN_MS) {
            return;
        }

        currentImage = IMAGES[RANDOM.nextInt(IMAGES.length)];
        flashStart = now;
        lastFlash = now;
        mc.getSoundManager().play(SimpleSoundInstance.forUI(BELL, 1.0F, 1.0F));
    }

    // --- отрисовка ---------------------------------------------------------

    private static void render(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker) {
        if (flashStart < 0L) {
            return;
        }
        if (Minecraft.getInstance().level == null) {
            flashStart = -1L;
            return;
        }

        long elapsed = System.currentTimeMillis() - flashStart;
        if (elapsed >= FLASH_DURATION_MS) {
            flashStart = -1L;
            return;
        }

        int alpha = Math.round((1.0F - (float) elapsed / FLASH_DURATION_MS) * 255.0F);
        int argb = (alpha << 24) | 0x00FFFFFF;

        int w = graphics.guiWidth();
        int h = graphics.guiHeight();

        // картинка растягивается на весь экран
        graphics.blit(RenderPipelines.GUI_TEXTURED, currentImage,
                0, 0, 0.0F, 0.0F, w, h, w, h, argb);
    }
}
