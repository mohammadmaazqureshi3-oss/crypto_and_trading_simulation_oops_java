import java.util.List;

public class ConservativeTrader extends Trader{

    private double maxInvestmentPerTrade;

    public ConservativeTrader(String name, double cash , double maxInvestmentPerTrade){
        super(name , cash);
        this.maxInvestmentPerTrade = maxInvestmentPerTrade;
        setRiskTolerance(0.2);
    }

    @Override

    public void decideTrade(Exchange exchange){

        try {

            List <Asset> assets = exchange.getAssets();

            MarketCondition condition = exchange.getMarketCondition();
            if (condition == MarketCondition.BULL_MARKET || condition == MarketCondition.STABLE) {

                Asset stableAsset = null;
                double lowestVolatility = Double.MAX_VALUE;

                for (Asset a : assets) {
                    double volatility = Math.abs(a.getPrice() - a.getInitialPrice()) / a.getInitialPrice();

                    if (volatility < lowestVolatility) {
                        lowestVolatility = volatility;
                        stableAsset = a;
                    }
                }

                if (stableAsset != null && getCash() >= stableAsset.getPrice()){

                    double maxUnits = Math.floor(Math.min(maxInvestmentPerTrade, getCash()) / stableAsset.getPrice());

                    if (maxUnits >= 1) {
                        buy(stableAsset, Math.min(1, maxUnits));
                    }
                }


            }
            
        } 
        
        catch (TradingException e ) {

            System.out.println( getName() + " trading error: " + e.getMessage());
        }
    }
    
}