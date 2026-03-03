public abstract class Event{

    private int tick;

    public Event (int tick){
        this.tick = tick;
    }

    public void setTick(){
        this.tick = tick;
    }

    public int getTick(){
        return tick;
    }
    
    public abstract void execute();
}