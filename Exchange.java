import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import java.util.Random;



public class Exchange {

    private final List<Asset> assets = new ArrayList<>();
    private MarketCondition currentCondition;
    private boolean marketOpen;
    private double globalVolatility = 1.0;


    public Exchange(){
        this.currentCondition = MarketCondition.STABLE;
    }

    public void addAsset(Asset a) throws InvalidAssetException {
        if(a == null){
            throw  new InvalidAssetException ("Asset can't be null");
        }

        if(assets.contains(a)){
            throw new InvalidAssetException ("Duplicate Asset is not allowed");
        }

        assets.add(a);
    } 
    
     public List<Asset> getAssets() {
        return Collections.unmodifiableList(assets);
    }

    public void setMarketCondition(MarketCondition condition) {
        this.currentCondition = condition;
    }

     public MarketCondition getMarketCondition() {
        return currentCondition;
    }

    public void setMarketStatus(boolean open) {
        marketOpen = open;
        System.out.println(open ? "Market opened." : "Market closed.");
    }


    public boolean isMarketOpen() {
        return marketOpen;
    }

    public void updatePrices(double minChange, double maxChange) 
    throws MarketClosedException {
        if (!marketOpen)
            throw new MarketClosedException();

        Random rnd = new Random();
        for (Asset a : assets) {
            double change = calculatePriceChange(rnd, minChange, maxChange);
            a.updatePrice(change);
        }
    }

    private double calculatePriceChange(Random rnd, double minChange, double maxChange) {
        double baseChange = minChange + rnd.nextDouble() * (maxChange - minChange);
        double trendedChange = baseChange + currentCondition.getTrendBias();
        double conditionScaledChange = trendedChange * currentCondition.getVolatilityMultiplier();
        return conditionScaledChange * this.globalVolatility;
    }
    
    


    public void setGlobalVolatility(double volatility) {
        this.globalVolatility = Math.max(0.1, volatility);
    }
}