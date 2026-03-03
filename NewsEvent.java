public class NewsEvent extends Event {

    private String news;

    private Exchange exchange;

    public NewsEvent(int tick, String news, Exchange exchange) {
        super(tick);
        this.news = news;

        this.exchange = exchange;
    }

    @Override
    public void execute() {

        System.out.println("\n BREAKING NEWS - Tick " + getTick()+ ": " + news);
        
        if (exchange != null) {
            try {

                exchange.updatePrices(-3, 5);
            } 
            
            catch (MarketClosedException e) {
                System.out.println("Cannot apply news impact: " + e.getMessage());
            } 
            
            catch (Exception e) {
                System.out.println(" Error applying news impact: " + e.getMessage());
            }
        }
    }
}