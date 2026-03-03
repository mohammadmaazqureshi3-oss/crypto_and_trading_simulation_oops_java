import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class SimulationEngine {

    private final List<Event> events = new ArrayList<>();

    public void scheduleEvent(Event e) {

        if (e != null) {
            events.add(e);
        }
    }

    public void run() {

        events.sort(Comparator.comparingLong(Event::getTick));

        for (Event e : events) {
            try {

                e.execute();
            }
            
            catch (Exception ex) {

                System.err.println("Error executing event at tick "
                        + e.getTick() + ": " + ex.getMessage());
                        
            }
        }
    }
}
