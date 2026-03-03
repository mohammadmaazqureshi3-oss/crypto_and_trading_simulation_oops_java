class InsufficientFundsException extends TradingException{

    private double required ;
    private double available;


    public InsufficientFundsException(double required , double available){
        super(String.format("Insuffcient balance : Required $%.2f , Available $%.2f", required , available));
        this.required = required;
        
        this.available = available;
    }


    public  double getRequired(){
        return required;
    }

    public double getavailable(){

        return required;
    }
}