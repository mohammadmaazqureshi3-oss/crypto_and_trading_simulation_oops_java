public abstract class Trader{

    private String name;
    private double cash;
    private Portfolio portfolio = new Portfolio();
    private double riskTolarance = 0.1;



    public Trader(String name , double cash){
        this.name = name;
        this.cash = cash;
    }


    public void setName( String name){
        this.name = name;
    }

    public void setCash( double  cash){
        this.cash = cash;
    }

    public void setPortfolio( Portfolio portfolio ){
        this.portfolio = portfolio;
    }

    public void setRiskTolerance(double riskTolarance) {


    this.riskTolarance = Math.max(0.0, Math.min(1.0, riskTolarance));
    }

    public String getName(){
        return name;
    }

    public double getCash(){
        return cash;
    }

    public Portfolio getPortfolio(){

        return portfolio;
    }


    public double getRiskTolerance() { 

        return riskTolarance; 
        }

    public boolean buy(Asset a, double amount) throws TradingException {

    if (a == null) {
        throw new TradingException("null");
    }


    if (amount <= 0) {

        throw new TradingException("Amount must be positive: " + amount);
    }


    double cost = a.getPrice() * amount;

    if (cash < cost) {

        throw new InsufficientFundsException(cost, cash);
    }

    try {

        cash -= cost;
        portfolio.addAsset(a, amount);
        return true;

    } 

    catch (Exception e) {

        cash += cost; 
        throw new TradingException("Buy transaction failed: " + e.getMessage(), e);
    }
    }

    public boolean sell(Asset a, double amount) throws TradingException {
    if (a == null){ 

        throw new TradingException("null");
    }
    if (amount <= 0) {

        throw new TradingException("Amount must be positive: " + amount);
        }


    double holding = portfolio.getHolding(a);


    if (holding < amount){

        throw new TradingException(

        String.format("Insufficient holdings: Have %.2f, trying to sell %.2f", holding, amount));
    }

    try {

        double revenue = a.getPrice() * amount;
        cash += revenue;
        portfolio.removeAsset(a, amount);

        return true;
    } 
    
    catch (Exception e) {
        
        throw new TradingException("Sell transaction failed: ");
    }
}

    public abstract void decideTrade(Exchange exchange);

}