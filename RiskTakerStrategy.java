import java.util.List;
import java.util.Random;



public class RiskTakerStrategy implements Strategy {
    Random rand = new Random();

    public void execute(BotTrader bot , Exchange exchange){
        if(bot == null || exchange == null ||  exchange.getAssets().isEmpty()){
            return;
        }

        List<Asset> assets = exchange.getAssets();

        for(int i = 0 ; i < 2 ; i++){
            try{
                
                Asset randAsset = assets.get(rand.nextInt(assets.size()));

                if(rand.nextBoolean()){

                    if (bot.getCash() >= randAsset.getPrice() * 2) {
                        bot.buy(randAsset, 2);


                    } 
                    
                    else if (bot.getCash() >= randAsset.getPrice()) {
                        bot.buy(randAsset, 1);

                    } 
                    
                    else {
                    
                    double holding = bot.getPortfolio().getHolding(randAsset);

                    if (holding >= 1) {
                        bot.sell(randAsset, Math.min(1, holding));
                    }
                }
            } 
            
            }
            catch (TradingException e){
                System.out.println(e);
            }
        }
    }
}