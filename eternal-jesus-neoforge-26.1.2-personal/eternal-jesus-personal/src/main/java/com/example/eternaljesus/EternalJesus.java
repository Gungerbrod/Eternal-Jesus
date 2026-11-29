package com.example.eternaljesus;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;

/**
 * Eternal Jesus — клиентский мод.
 * Когда здоровье игрока падает ниже 2 сердец, на экране мелькает картинка
 * и играет звук колокола.
 */
@Mod(value = EternalJesus.MOD_ID, dist = Dist.CLIENT)
public class EternalJesus {
    public static final String MOD_ID = "eternaljesus";

    public EternalJesus(IEventBus modEventBus) {
        // регистрация HUD-слоя (шина мода)
        modEventBus.addListener(JesusOverlay::registerLayers);
        // проверка здоровья каждый клиентский тик (игровая шина)
        NeoForge.EVENT_BUS.addListener(JesusOverlay::onClientTick);
    }
}
