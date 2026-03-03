class MarketClosedException extends Exception{

    public MarketClosedException(){
        super("Market is currently closed for trading");
    }
}

