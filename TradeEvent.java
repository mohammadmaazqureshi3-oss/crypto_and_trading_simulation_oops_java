import java.util.List;
import java.util.Random;


public class TradeEvent extends Event {

    private List<Trader> bots;
    private Exchange exchange;

    public TradeEvent(int tick, List<Trader> bots, Exchange exchange) {

        super(tick);
        this.bots = bots;
        this.exchange = exchange;
    }

    @Override
    public void execute() {
        if (bots != null && exchange != null) { 

            System.out.println("\n Trading Session - Tick " + getTick());


            int activeTrades = 0;
            for (Trader trader : bots) {

                try {

                    double initialCash = trader.getCash();
                    trader.decideTrade(exchange);
                    double finalCash = trader.getCash();

                    double cashChange = Math.abs(initialCash - finalCash);
                   if (cashChange > 100) {

                        activeTrades++;
                        String action = finalCash < initialCash ? "BOUGHT" : "SOLD";

                        System.out.printf("%s %s $%.0f worth of assets\n", 

                        trader.getName(), action, cashChange);
                    }
                    
                }
                
                catch (Exception e) {
                    System.out.println(trader.getName() + " encountered error during trading: " + e.getMessage());
                }
            }
            

            if (activeTrades == 0) {
                System.out.println("No significant trading activity this session");
            } 
            else {
                System.out.printf("%d bots executed significant trades\n", activeTrades);
            }
        }
    }
}