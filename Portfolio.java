import java.util.HashMap;
import java.util.Map;

public class Portfolio {
    private final Map<Asset, Double> holdings = new HashMap<>();

    public void addAsset(Asset asset, double quantity){
        if(asset == null || quantity <= 0){
            return ;

        }

        holdings.merge(asset , quantity , Double::sum);
    }

    public void removeAsset(Asset asset , double quantity){
        if(asset == null || quantity <= 0){
            return;
        }

        double current = holdings.getOrDefault(asset , 0.0);
        double updated = current - quantity;

        if(updated > 0){
            holdings.put(asset , updated);
        }
        else{
            holdings.remove(asset);
        }
    }


    public double getHolding(Asset asset){
        return holdings.getOrDefault(asset, 0.0);
    }

    public double getTotalValue(){
        double total = 0;

        for(Map.Entry<Asset , Double> entry : holdings.entrySet()){
            total += entry.getKey().getPrice() * entry.getValue();
        } 
        return total;
    }

     public Map<Asset , Double> getHoldings(){
        return new HashMap<>(holdings);
     }
}