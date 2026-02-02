package com.trading.strategy;

public class TradingStrategy {
    // Parameter Wajib
    private String name;
    private String pair;

    // Parameter Opsional (Punya nilai default)
    private String timeframe;
    private double stopLoss;
    private double takeProfit;
    private boolean useRSI;
    private boolean useMACD;

    // Constructor PRIVATE: Cuma bisa diakses sama Builder
    private TradingStrategy(Builder builder) {
        this.name = builder.name;
        this.pair = builder.pair;
        this.timeframe = builder.timeframe;
        this.stopLoss = builder.stopLoss;
        this.takeProfit = builder.takeProfit;
        this.useRSI = builder.useRSI;
        this.useMACD = builder.useMACD;
    }

    public void executeLogic() {
        System.out.println("Running Strategy: " + this.toString());
    }

    @Override
    public String toString() {
        return String.format(
                "[%s] on %s | TF: %s | SL: %.1f%% | TP: %.1f%% | Indicators: [RSI:%b, MACD:%b]",
                name, pair, timeframe, stopLoss, takeProfit, useRSI, useMACD);
    }

    // --- STATIC INNER CLASS: BUILDER ---
    public static class Builder {
        // Copy variable yg sama
        private String name;
        private String pair;
        private String timeframe = "1h"; // Default value
        private double stopLoss = 1.0;
        private double takeProfit = 2.0;
        private boolean useRSI = false;
        private boolean useMACD = false;

        public Builder(String name, String pair) {
            this.name = name;
            this.pair = pair;
        }

        public Builder setTimeframe(String timeframe) {
            this.timeframe = timeframe;
            return this; // Return this agar bisa chaining method
        }

        public Builder setRiskManagement(double stopLoss, double takeProfit) {
            this.stopLoss = stopLoss;
            this.takeProfit = takeProfit;
            return this;
        }

        public Builder addRSI() {
            this.useRSI = true;
            return this;
        }

        public Builder addMACD() {
            this.useMACD = true;
            return this;
        }

        public TradingStrategy build() {
            return new TradingStrategy(this);
        }
    }
}