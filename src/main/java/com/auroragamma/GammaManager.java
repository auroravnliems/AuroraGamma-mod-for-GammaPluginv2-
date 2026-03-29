package com.auroragamma;

import com.auroragamma.config.ModConfig;

public class GammaManager {

    private static double gammaValue = 1.0;

    private GammaManager() {}


    public static double getGamma() {
        return gammaValue;
    }

    public static int getGammaPercent() {
        return (int) Math.round(gammaValue * 100);
    }

    public static void setGammaFromServer(int percent) {
        double value = percent <= 0 ? 1.0 : percent / 100.0;
        setGamma(value);
    }

    public static void setGamma(double value) {
        gammaValue = value;
        ModConfig.get().gammaValue = value;
        ModConfig.save();
        AuroraGamma.LOGGER.info("[AuroraGamma] Gamma set to {}% ({})", (int)(value * 100), value);
    }

    public static void loadFromConfig() {
        gammaValue = ModConfig.get().gammaValue;
    }
}
