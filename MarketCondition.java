public enum MarketCondition{
    BULL_MARKET(1.4, 0.9 ), 
    BEAR_MARKET(-1.3, 1.1 ),
    VOLATILE(0.1 , 1.9), 
    STABLE(0.1, 0.3), 
    CRASH(-2.8, 2.8);

    private final double trendBias;
    private final double volatilityMultiplier;


    MarketCondition(double trendBias, double volatilityMultiplier) {
        this.trendBias = trendBias;
        this.volatilityMultiplier = volatilityMultiplier;
    }

    public double getTrendBias() { 
        return trendBias; 
    }

    public double getVolatilityMultiplier() { 
        return volatilityMultiplier;
    }
}