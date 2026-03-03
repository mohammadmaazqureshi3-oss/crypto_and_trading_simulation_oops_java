import java.util.List;
import java.util.Random;


public class RandomStrategy implements Strategy{

    protected Random rand = new Random();

    public void execute(BotTrader bot , Exchange exchange){
        if(bot == null || exchange == null || exchange.getAssets().isEmpty()){
            return;
        }

        try {
            List<Asset> assets = exchange.getAssets();
            Asset randomAsset = assets.get(rand.nextInt(assets.size()));

            if (rand.nextBoolean() && bot.getCash() >= randomAsset.getPrice()){
                bot.buy(randomAsset , 1);
            }
            else{
                if (bot.getPortfolio().getHolding(randomAsset) >= 1) {
                    bot.sell(randomAsset, 1);
                }
            }
        }
        catch(TradingException e){
        }
    }
}