public abstract class Asset{
    private String name; 
    private double price;
    private final double initialPrice;


    public Asset(String name, double price){
        this.name = name ; 
        this.price = price; 
        this.initialPrice = price;
    }

    public void setName( String name){
        this.name = name ;
    }
    public void setPrice(double newPrice){
        this.price = newPrice;
    }

    public String getName(){
        return name;
    }

    public double getPrice(){
        return price;
    }

    public double getInitialPrice(){
        return initialPrice;
    }


    public void updatePrice(double percentChange){
        price += price * (percentChange / 100  );
        if (price < 0 ){
            price = 0.01;
        }
    }

    public String toString(){
        return name + "  $"+ String.format("%.2f", price);
    }
}