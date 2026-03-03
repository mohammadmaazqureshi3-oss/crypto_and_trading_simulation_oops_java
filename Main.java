import java.util.Random;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;

public class Main {
    public static void main(String[] argu) {

        SimulationConfiguration config = new SimulationConfiguration();
        config.setSimulationDays(10);
        config.setInitialCondition(MarketCondition.BEAR_MARKET);
        config.setInitialVolatility(1.3);
        config.setNewsEnabled(true);
        config.setNewsFrequency(0.4);
        config.setMarketCrashProbability(0.1);

        System.out.println("    ENHANCED CRYPTO & STOCK TRADING SIMULATOR - CUSTOMIZABLE " + config.getSimulationDays() + "-DAY SIMULATION");
        System.out.println("================================================================================");

        try {
            Exchange exchange = new Exchange();
            exchange.setMarketCondition(config.getInitialCondition());
            exchange.setGlobalVolatility(config.getInitialVolatility());
            exchange.setMarketStatus(true);


            addAssetsToExchange(exchange);


            Map<String, Double> initialPrices = new HashMap<>();
            for (Asset asset: exchange.getAssets() ){
                
                initialPrices.put(asset.getName(), asset.getPrice());
            }

            List<Trader> bots = createDiverseBots();

            Map<String , Double> initialBotValues = new HashMap<>();
            for(Trader bot : bots){

                initialBotValues.put(bot.getName() ,  bot.getCash());
            }

            printInitialStatus(exchange, bots, config); 
            runCustomizableSimulation(exchange, bots, config); 
            
            printFinalSummary(exchange, bots, initialPrices, initialBotValues);






        } catch (Exception e) {

            System.out.println(" X Simulation Fail" + e.getMessage());
           
        }
    }

    private static  void addAssetsToExchange(Exchange exchange) throws InvalidAssetException {


        exchange.addAsset(new Stock("GUCI", 150));
        exchange.addAsset(new Stock("AAPL" , 700));
        exchange.addAsset(new Stock("FERI", 530));
        exchange.addAsset(new Stock("PRDA", 300.0));
        exchange.addAsset(new Stock("AMZN", 3400.0));
        exchange.addAsset(new Stock("LMBG", 360.0));
        exchange.addAsset(new Stock("NFLX", 520.0));
        exchange.addAsset(new Stock("NVDA", 220.0));

     

        exchange.addAsset(new Crypto("Bitcoin", 30000.0));
        exchange.addAsset(new Crypto("Ethereum", 2000.0));
        exchange.addAsset(new Crypto("Cardano", 1.20));
        exchange.addAsset(new Crypto("SHIBAINU", 350.0));
        exchange.addAsset(new Crypto("Solana", 90.0));
        exchange.addAsset(new Crypto("Dogecoin", 0.25));
    }

    private static List<Trader> createDiverseBots(){

        List<Trader> bots = new ArrayList<>();

        bots.add( new BotTrader("Alphabot" , 10000 , new RandomStrategy()));
        bots.add( new BotTrader("Momentumbot", 10000, new MomentumStrategy()));
        bots.add(new BotTrader("ValueBot", 10000, new ValueStrategy()));
        bots.add(new BotTrader("RiskTaker" , 10000 , new RiskTakerStrategy()));

        bots.add(new  ConservativeTrader("SafeBot" , 12000, 10000));


        return bots;


    }

    private static void printInitialStatus(Exchange exchange , List<Trader> bots, SimulationConfiguration config){
        System.out.println("\n=== SIMULATION CONFIGURATION ===\n");

        System.out.println("Simulation Days: " + config.getSimulationDays());
        System.out.println("Initial Market Condition" + config.getInitialCondition());
        System.out.println("Initial Volatility: " + config.getInitialVolatility() );

        System.out.println("News Events: " + (config.isNewsEnabled() ? "Enabled" : "Disabled") + 
        " (" + (config.getNewsFrequency() * 100) + "% chance per day)");
        System.out.println("Market Crash Risk: " + (config.getMarketCrashProbability() * 100)+ "% per day");   


        System.out.println("\n=== INITIAL MARKET STATUS ===\n");
        System.out.printf("%-15s | %-12s | %-8s%n", "Asset", "Price", "Type");
        System.out.println("-----------------------------------------------------");

        for (Asset asset : exchange.getAssets()){
            String type = asset instanceof Stock ? "Stock" : "Crypto";
            System.out.printf("%-15s | $%-11.2f | %-8s%n", asset.getName(), asset.getPrice(), type);

        }

        System.out.println("\n=== INITIAL BOT STATUS ===\n");
        System.out.printf("%-15s | %-12s | %-15s | %-10s%n", "Bot Name", "Cash", "Type", "Risk Level");
        System.out.println("-----------------------------------------------------");

        for(Trader bot: bots){

            String botType;
            if (bot instanceof BotTrader){
                botType = ((BotTrader) bot).getStrategy().getClass().getSimpleName();
            }
            else if (bot instanceof ConservativeTrader) {
                botType = "Conservative";
            }
            
            else {
                botType = bot.getClass().getSimpleName();
            }

            System.out.printf("%-15s | $%-11.2f | %-15s | %.0f%%\n", 
            bot.getName(), bot.getCash(), botType, bot.getRiskTolerance() * 100);


        }

    }

  private static void runCustomizableSimulation(Exchange exchange, List<Trader> bots, SimulationConfiguration config) {
    exchange.setMarketStatus(true);
    Random random = new Random();
    int eventTick = 1;

    System.out.println("\n=== STARTING CUSTOMIZABLE SIMULATION ===\n");

    for (int day = 1; day <= config.getSimulationDays(); day++) {
        SimulationEngine engine = new SimulationEngine();

        System.out.println("------------------------------------------------------------");
        System.out.println("                   DAY " + day + " TRADING");
        System.out.println("------------------------------------------------------------\n");

        if (random.nextDouble() < 0.3) {
            MarketCondition[] conditions = MarketCondition.values();
            MarketCondition newCondition = conditions[random.nextInt(conditions.length)];
            exchange.setMarketCondition(newCondition);
        }

        engine.scheduleEvent(new PriceChangeEvent(eventTick++, exchange, -2, 5));
        engine.scheduleEvent(new TradeEvent(eventTick++, bots, exchange));

        if (config.isNewsEnabled() && random.nextDouble() < config.getNewsFrequency()) {
            String[] newsEvents = {
                "Federal Reserve announces interest rate decision!",
                "Major tech company reports earnings beat expectations!",
                "Cryptocurrency regulation news affects market sentiment!",
                "Economic growth data released - markets react!",
                "Breaking: Major merger announced in tech sector!"
            };
            engine.scheduleEvent(new NewsEvent(eventTick++, newsEvents[random.nextInt(newsEvents.length)], exchange));
        }

        if (random.nextDouble() < config.getMarketCrashProbability()) {
            double crashSeverity = 0.05 + random.nextDouble() * 0.1;
            engine.scheduleEvent(new MarketCrashEvent(eventTick++, exchange, crashSeverity));
        }

        engine.scheduleEvent(new PriceChangeEvent(eventTick++, exchange, -2, 6));
        engine.scheduleEvent(new TradeEvent(eventTick++, bots, exchange));
        engine.scheduleEvent(new DailySummaryEvent(eventTick++, day, bots, exchange));

        engine.run();
    }

    System.out.println("\n============================================================");
    System.out.println("                 SIMULATION COMPLETED SUCCESSFULLY!");
    System.out.println("============================================================");
}



    private static void printFinalSummary(Exchange exchange, List<Trader> bots, 
            Map<String, Double> initialPrices, Map<String, Double> initialBotValues) {
        
        System.out.println("\n============================================================");
        System.out.println("                  FINAL SIMULATION SUMMARY");
        System.out.println("============================================================\n");

        
        System.out.println("=== ASSET PERFORMANCE SUMMARY ===\n");
        System.out.printf("%-15s | %-12s | %-12s | %-12s | %-8s%n", 
            "Asset", "Initial", "Final", "Change ($)", "Change (%)");
        System.out.println("-------------------------------------------------------------");
        
        double totalMarketChange = 0;
        int assetCount  = 0;
        

        for (Asset asset : exchange.getAssets()) {
            double initial = initialPrices.get(asset.getName());
             double current = asset.getPrice();
            double change = current - initial;
            double changePercent = (change / initial) * 100;
            totalMarketChange += changePercent;
            assetCount++;
            String changeSymbol = change >= 0 ? "\u2191" : "\u2193";
            
            System.out.printf("%-15s | $%-11.2f | $%-11.2f | %s$%-9.2f | %+7.2f%%%n", 
                asset.getName(), initial, current, changeSymbol, Math.abs(change), changePercent);
        }
        
        
        System.err.println("\n");
        System.out.printf("MARKET AVERAGE: %+.2f%%\n", totalMarketChange / assetCount);
        
        System.out.println("\n=== TOP PERFORMING ASSETS ===");
        
        exchange.getAssets().stream()
            .sorted((a1, a2) -> { 
                double change1 = ((a1.getPrice() - initialPrices.get(a1.getName())) / initialPrices.get(a1.getName())) * 100;
                double change2 = ((a2.getPrice() - initialPrices.get(a2.getName())) / initialPrices.get(a2.getName())) * 100;
                return Double.compare(change2, change1); 
            })
            .limit(3) 
            .forEach(asset -> { 
                double initial = initialPrices.get(asset.getName());
                double changePercent = ((asset.getPrice() - initial) / initial) * 100;
                System.out.printf("   %s: %+.2f%%\n", asset.getName(), changePercent);
            });
        
        System.out.println("\n=== BOT PERFORMANCE SUMMARY ===\n");
        System.out.printf("%-15s | %-12s | %-12s | %-12s | %-12s | %-8s%n", 
            "Bot Name", "Initial", "Cash", "Holdings", "Total Value", "Return (%)");
        System.out.println("-------------------------------------------------------------");

        
        List<BotPerformance>  botPerformances = new ArrayList<>();
        
        for (Trader bot : bots) 
        {
            double initialValue = initialBotValues.get(bot.getName());
          double currentCash = bot.getCash(); 
            double holdingsValue = bot.getPortfolio().getTotalValue();
            double totalValue = currentCash + holdingsValue; 
            double returnPercent = ((totalValue - initialValue) / initialValue) * 100;
            
            botPerformances.add(new BotPerformance(bot.getName(), returnPercent, totalValue));
            String performanceSymbol = returnPercent >= 0 ? "\u25B2" : "\u25BC";
            
            System.out.printf("%-15s | $%-11.2f | $%-11.2f | $%-11.2f | $%-11.2f | %s%+6.2f%%%n", 
                bot.getName(), initialValue, currentCash, holdingsValue, totalValue, 
                performanceSymbol, returnPercent);
        }
        
        System.out.println("\n=== BOT RANKINGS ===");
        botPerformances.stream()
            .sorted((b1, b2) -> Double.compare(b2.returnPercent, b1.returnPercent)) 
            .forEach(bot -> {
                String medal = bot.returnPercent > 5 ? "\u2605" : bot.returnPercent > 0 ? "\u272D" : "\u272E";
                System.out.printf("   %s %s: %+.2f%% return ($%.2f total)\n", 
                    medal, bot.name, bot.returnPercent, bot.totalValue);
            });
        
        System.out.println("\n=== TRADING STATISTICS ===\n");

        
        int totalTrades = 0;
        for (Trader bot : bots) {
            if (bot instanceof BotTrader) {
                totalTrades += ((BotTrader) bot).getTradeCount();
            }
        }
        
        System.out.printf("Total Trades Executed: %d\n", totalTrades);
        System.out.printf("Average Trades per Bot: %.1f\n", (double) totalTrades / bots.size());
    
        System.out.println("\n============================================================");
        System.out.println("                 SIMULATION COMPLETED SUCCESSFULLY!");
        System.out.println("============================================================\n");
    }


    private static class BotPerformance {
        String name;
        double returnPercent;
        double totalValue;
        
        BotPerformance(String name, double returnPercent, double totalValue) {
            this.name = name;
            this.returnPercent = returnPercent;
            this.totalValue = totalValue;

        }




    }
    
}