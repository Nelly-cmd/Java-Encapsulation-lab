public class Main{
    public static void main(String[] args){
        EventManager manager = new EventManager();
        Event event1 = new Event("AD3C7", "Fixing Broken Moulds", "Favour Centre", 250.00, 150);
        Event event2 = new Event("AB5A2", "Sip and Paint", "Sweet Touch, Accra", 150.00, 50);
        Event event3 = new Event("AF6P9", "Pool Side Praise", "University of Ghana", 100.00, 300);

        manager.addEvent(event1);
        manager.addEvent(event2);
        manager.addEvent(event3);

        System.out.println("\n--- Testing Duplicate ID Check ---");
        Event duplicateEvent = new Event("AD3C7", "Duplicate Show", "Perez Dome", 200.00, 40);
        manager.addEvent(duplicateEvent);

        System.out.println("\n--- Testing Bookings & Cancellations ---");
        manager.bookTickets("AD3C7", 20);   // Valid booking (20 sold, 80 left)
        manager.bookTickets("AB5A2", 60);   // Invalid: exceeds 50 capacity
        manager.bookTickets("AB5A2", 10);   // Valid booking (10 sold, 40 left)
        manager.cancelTickets("AD3C7", 5);  // Valid cancellation (15 sold, 85 left)
        manager.bookTickets("E999", 5);    // Invalid: event ID does not exist

        System.out.println("\n--- Final Event Summary ---");
        manager.displayAllEvents();
        System.out.println("Total Revenue: GHS " + manager.calculateTotalRevenue());
    }
}
    

