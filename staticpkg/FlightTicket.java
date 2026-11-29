package staticpkg;

public class FlightTicket {
  public int flightNumber;
  public int seatNumber;
  public String ticketCategory;
  public int ticketId;

  public static int availableSeats = 50;
  
  FlightTicket(int flightNumber, int seatNumber, String ticketCategory, int ticketId) {
     this.flightNumber = flightNumber;
     this.seatNumber = seatNumber;
     this.ticketCategory = ticketCategory;
     this.ticketId = ticketId;
  }

  public static void main(String[] args) {
    FlightTicket ticket1 = new FlightTicket(121, 1, "Economy", 12345);
    availableSeats--; // ticket1.availableSeats--;
    System.out.println("Available Seats now: " + availableSeats);

    FlightTicket ticket2 = new FlightTicket(121, 2, "Economy", 12346);
    availableSeats--;
    System.out.println("Available Seats Now: " + availableSeats);

    FlightTicket ticket3 = new FlightTicket(121, 3, "Economy", 12347);
    availableSeats--;
    System.out.println("Available Seats Now: " + availableSeats);
  }

  // private static void createTicket(int i, String economy, int i2) {

  }

// }
