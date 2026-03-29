package com.auroragamma;

import com.auroragamma.config.ModConfig;
import com.auroragamma.network.GammaPayload;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AuroraGamma implements ClientModInitializer {

    public static final Logger LOGGER = LoggerFactory.getLogger("AuroraGamma");
    public static final String NAMESPACE = "auroragamma";

    @Override
    public void onInitializeClient() {
        ModConfig.load();
        GammaManager.loadFromConfig();

        PayloadTypeRegistry.playS2C().register(GammaPayload.ID, GammaPayload.CODEC);

        ClientPlayNetworking.registerGlobalReceiver(GammaPayload.ID, (payload, context) -> {
            int gammaPercent = payload.gammaPercent();
            context.client().execute(() -> {
                GammaManager.setGammaFromServer(gammaPercent);
            });
        });

        LOGGER.info("[AuroraGamma] Initialized! Waiting for server gamma commands on channel '{}'.",
                NAMESPACE + ":gamma");
    }
}
