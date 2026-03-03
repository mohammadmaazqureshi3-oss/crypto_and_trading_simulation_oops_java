public class SimulationConfiguration{

    private int simulationDays ;
    private MarketCondition initialCondition ;
    private double initialVolatility;
    private boolean enableNews ;
    private double newsFrequency ;
    private double marketCrashProbability ;

    public int getSimulationDays(){


        return simulationDays;

    } 

    public void setSimulationDays(int days){


        this.simulationDays = Math.max(1 , days);


    }

    public MarketCondition getInitialCondition(){


        return initialCondition;


    }

    public void setInitialCondition (MarketCondition condition){


        this.initialCondition = condition;


    }

    public double getInitialVolatility() { 

        return initialVolatility; 
    }


    public void setInitialVolatility(double volatility) { 


        this.initialVolatility = Math.max(0.1, volatility); 

    }

    public boolean isNewsEnabled() { 

        return enableNews; 


    }


    public void setNewsEnabled(boolean enabled) { 


        this.enableNews = enabled; 
    }

    public double getNewsFrequency() { 

        return newsFrequency; 

    }

    public void setNewsFrequency(double frequency) { 

        this.newsFrequency = Math.max(0.0, Math.min(1.0, frequency));


    }

    public double getMarketCrashProbability() { 


        return marketCrashProbability; 
    }
    public void setMarketCrashProbability(double probability) { 

        this.marketCrashProbability = Math.max(0.0, Math.min(0.8, probability));
        
         
    }

}