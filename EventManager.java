import java.util.ArrayList;
import java.util.List;

public class EventManager {
    private List<Event> events;
    public EventManager() {
        this.events = new ArrayList<>();

    }
   public Event findEvent(String eventId) {
    for (Event event : events) {
        if (event.getEventId().equalsIgnoreCase(eventId)) {
            return event;
        }
    }
    return null;
}   
public void addEvent(Event event){
if (findEvent(event.getEventId()) == null) {
    events.add(event);
    System.out.println("Event added successfully: " + event.getEventName());
} else{
    System.out.println("An event with ID " + event.getEventId() + " already exists.");
}
}
public void bookTickets(String eventId, int quantity){
    Event event = findEvent(eventId);
        if (event!= null) {
            event.bookTickets(quantity);
} else {
    System.out.println("Event not found.");
}
}
public void cancelTickets(String eventId, int quantity){
    Event event = findEvent(eventId);
    if (event!= null) {
        event.cancelTickets(quantity);
    } else{
        System.out.println("Event not found");
    }
}
public double calculateTotalRevenue() {
    double total = 0;
    for (Event event : events) {
        total += event.calculateRevenue();
    }
    return total;
}
public void displayAllEvents() {
    if (events.isEmpty()) {
        System.out.println("No events scheduled.");
    } else {
        for (Event event : events) {
            System.out.println(event);
        }
    }
}
}