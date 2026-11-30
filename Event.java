public class Event {
    private String eventId;
    private String eventName;
    private String venue;
    private double ticketPrice;
    private int totalTickets;
    private int ticketsSold;

    public Event(String eventId, String eventName, String venue, double ticketPrice, int totalTickets){
        this.eventId = eventId;
        this.eventName = eventName;
        this.venue = venue;
        this.ticketPrice = ticketPrice;
        this.totalTickets = totalTickets;
        this.ticketsSold = 0;
    }
    public String getEventId() {
        return  eventId;
    }
    public String getEventName(){
        return eventName;
    }
    public String getVenue(){
        return venue;
    }
    public double getTicketPrice(){
        return ticketPrice;
    }
    public int getTotalTickets(){
        return totalTickets;
    }
    public int getTicketsSold(){
        return ticketsSold;
    }
    public void setEventName(String eventName){
        this.eventName = eventName;
    }
    public void setVenue(String venue){
        this.venue = venue;
    }
    public void setTicketPrice(double ticketPrice){
       if (ticketPrice > 0) {
       this.ticketPrice = ticketPrice;  
        } else {
            System.out.println("Ticket price must be greater than zero.");
        }
     }
     public void setTotalTickets(int totalTickets){
        if (totalTickets > 0 && totalTickets >= ticketsSold){
            this.totalTickets = totalTickets; } 
            else {
        System.out.println("Total tickets must be greater than zero and cannot be set below the number of tickets already sold.");
       }
    
}
    public int getAvailableTickets(){
      return totalTickets - ticketsSold;
      }
    public boolean bookTickets(int quantity){
        if (quantity > 0 && quantity <= getAvailableTickets ()) {
            ticketsSold += quantity;
            return true;
        } else {
            System.out.println("Not enough tickets available.");
            return false;
        }
    }
    public boolean cancelTickets(int quantity){
        if (quantity > 0 && quantity <= ticketsSold) {
            ticketsSold -= quantity;
            return true;
            } else {
                System.out.println("Exceeds tickets sold");
                return false;
            }
    }
    public double calculateRevenue(){
        return ticketsSold * ticketPrice;
    }
    @Override
public String toString() {
    return "Event ID: " + eventId + " | Name: " + eventName + " | Venue: " + venue +
           " | Price: " + ticketPrice + " | Sold: " + ticketsSold +
           " | Available: " + getAvailableTickets();
}
}
