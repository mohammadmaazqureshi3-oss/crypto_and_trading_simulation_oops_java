import java.util.List;

public class DailySummaryEvent extends Event {

    private int day;
    private List<Trader> bots;
    private Exchange exchange;

    
    public DailySummaryEvent(int tick, int day, List<Trader> bots, Exchange exchange) {
        super(tick);          
        
        this.day = day;
        this.bots = bots;
        this.exchange = exchange;

    }


    @Override

    public void execute() {

        System.out.println("End Of The Day " + day + " Summary\n");

        System.out.println("Current Asset Prices:\n");

        if (exchange != null) {

            List<Asset> assets = exchange.getAssets();

            int Show = Math.min(6, assets.size());

            for (int i = 0; i < Show; i++) {
                Asset asset = assets.get(i);

                double changePercent = ((asset.getPrice() - asset.getInitialPrice()) / asset.getInitialPrice()) * 100.0;

                String arrow = changePercent >= 0 ? "\u2191" : "\u2193"; 

                System.out.println("   " + arrow + " " + asset.getName()
                + ": $" + asset.getPrice() + " (" + (changePercent >= 0 ? "+" : "") 
                + String.format("%.2f", changePercent) + "%)");
            }

            if (assets.size() > Show) {

                
                System.out.println("  and " + (assets.size() - Show) + " more assets");
            }
        }
        
        else {

            System.out.println("No exchange data available.");
        }

        System.out.println("\nBot Portfolio Status:");


        if (bots != null && !bots.isEmpty()) {

            for (Trader bot : bots) {
                double cash = bot.getCash();
                double holdings = bot.getPortfolio().getTotalValue();

                double totalValue = cash + holdings;


                System.out.println("   " + bot.getName() + ": Cash $" + (int) cash
                        + " + Holdings $" + (int) holdings + " = Total $" + (int) totalValue);
            }
        } 
        
        else {
            
            System.out.println("No bot portfolio data available.");
        }

        System.out.println("\nDay " + day + " trading completed. Moving to next day...\n");
    }
}
