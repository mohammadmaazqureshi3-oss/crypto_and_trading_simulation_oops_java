import java.util.Random;

public class MarketCrashEvent extends Event {

    private Exchange exchange;
    private double crashSeverity;
    
    public MarketCrashEvent(int tick, Exchange exchange, double severity) {
        super(tick);
        this.exchange = exchange;
        this.crashSeverity = severity;
    }
    
    @Override
    public void execute() {
        System.out.println("\n MARKET CRASH EVENT - Tick " + getTick());
        System.out.println(" Severity: " + (crashSeverity * 100) + "% market decline");
        
        if (exchange != null) {
            try {


                exchange.setMarketCondition(MarketCondition.CRASH);
            
                Random random = new Random();
                for (Asset asset : exchange.getAssets()) {
                    double crashDrop = -(crashSeverity * 50 * (0.8 + random.nextDouble() * 0.4));
                    asset.updatePrice(crashDrop);
                }
                
                System.out.println("All assets severely impacted by market crash!");
                
            } catch (Exception e) {
                System.err.println("Error during market crash: " + e.getMessage());
            }
        }
    }
}
