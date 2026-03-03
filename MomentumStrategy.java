import java.util.Random;
import java.util.List;
import java.util.ArrayList;



class MomentumStrategy implements Strategy{
    Random rand = new Random();

    @Override

    public void execute(BotTrader bot, Exchange exchange){

        if(bot == null || exchange == null || exchange.getAssets().isEmpty()){
            return;
        }

        try {
            List<Asset> assets = exchange.getAssets();


            List<Asset> risingAssets = new ArrayList<>();

            for (Asset asset : assets) {

                if (asset.getPrice() > asset.getInitialPrice()) {

                    risingAssets.add(asset);
                }
            }
            if (!risingAssets.isEmpty() && bot.getCash() > 0) {

                Asset momentumAsset = risingAssets.get(rand.nextInt(risingAssets.size()));

                double maxUnits = Math.floor(bot.getCash() / momentumAsset.getPrice());

                if (maxUnits >= 1) {
                    double unitsToBuy = Math.min(3, maxUnits);

                    bot.buy(momentumAsset, unitsToBuy);
                }
            }
        }
        catch (TradingException e) {

            System.out.println(bot.getName() + " momentum strategy failed: " + e.getMessage());
        }
    }
}
    

