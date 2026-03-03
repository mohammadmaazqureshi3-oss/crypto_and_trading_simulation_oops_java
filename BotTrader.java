public class BotTrader extends Trader {

    private final Strategy strategy;
    private  int tradeCount = 0;

    public BotTrader(String name, double cash, Strategy strategy) {

        super(name, cash);
        this.strategy = strategy;
    }

    @Override
    public void decideTrade(Exchange exchange) {

        if (strategy != null && exchange != null) {
            strategy.execute(this, exchange);

            tradeCount++;


        }
    }

    public int getTradeCount() {

        return tradeCount;
    }

    public Strategy getStrategy() {
        
        return strategy;
    }
}
