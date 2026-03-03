import java.lang.Math;
import java.util.List;



public class ValueStrategy implements Strategy {
    @Override
    public void execute(BotTrader bot, Exchange exchange) {
        if (bot == null || exchange == null || exchange.getAssets().isEmpty()) {
            return;
        }

        try {
            Asset cheapestAsset = null;

            for (Asset asset : exchange.getAssets()) {

                if (cheapestAsset == null || asset.getPrice() < cheapestAsset.getPrice()) {
                    cheapestAsset = asset;
                }
            }

            if (cheapestAsset != null && bot.getCash() >= cheapestAsset.getPrice()) {

                double maxUnits = Math.floor(bot.getCash() / cheapestAsset.getPrice());

                if (maxUnits >= 1) {
                    double unitsToBuy = Math.min(2, maxUnits); 
                    bot.buy(cheapestAsset, unitsToBuy);
                }
            }
        } catch (TradingException e) {
            System.out.println( bot.getName() + " value strategy failed: " + e.getMessage());
        }
    }
}

    
