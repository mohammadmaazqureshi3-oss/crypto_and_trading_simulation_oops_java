public class PriceChangeEvent extends Event {
    private Exchange exchange;
    private double min, max;

    public PriceChangeEvent(int tick, Exchange exchange, double min, double max) {
        super(tick);
        this.exchange = exchange;
        this.min = min;
        this.max = max;
    }

    @Override
    public void execute() {
        if (exchange != null) {
            try {
                exchange.updatePrices(min, max);
                System.out.println("Tick " + getTick() + ": Market prices updated (range: " + min + "% to " + max + "%)");
            } 
            
            catch (MarketClosedException e) {
                System.out.println( getTick()+ ": " + e.getMessage());
            } 
            
            catch (Exception e) {
                System.out.println(getTick() + ": Error updating prices - " + e.getMessage());
            }
        }
    }
}
