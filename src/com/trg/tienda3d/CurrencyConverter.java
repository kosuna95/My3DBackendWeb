package com.trg.tienda3d;

public final class CurrencyConverter {
    // Tipo de cambio (ARS por 1 USD) — configurable desde el menú
    private static double EXCHANGE_RATE_ARS_PER_USD = 1500.0;

    private CurrencyConverter() {}

    public static double getExchangeRateArsPerUsd() {
        return EXCHANGE_RATE_ARS_PER_USD;
    }

    public static void setExchangeRateArsPerUsd(double value) {
        EXCHANGE_RATE_ARS_PER_USD = value;
    }

    public static double arsToUsd(double ars) {
        return ars / EXCHANGE_RATE_ARS_PER_USD;
    }

    public static double usdToArs(double usd) {
        return usd * EXCHANGE_RATE_ARS_PER_USD;
    }
}
