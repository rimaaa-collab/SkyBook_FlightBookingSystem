public class Flight {

    private int flightId;
    private String flightName;
    private String source;
    private String destination;
    private double ticketPrice;
    private int availableSeats;

    public Flight(int flightId,
                  String flightName,
                  String source,
                  String destination,
                  double ticketPrice,
                  int availableSeats) {

        this.flightId = flightId;
        this.flightName = flightName;
        this.source = source;
        this.destination = destination;
        this.ticketPrice = ticketPrice;
        this.availableSeats = availableSeats;
    }

    public int getFlightId() {
        return flightId;
    }

    public String getFlightName() {
        return flightName;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    @Override
    public String toString() {

        return "Flight ID: " + flightId +
                " | Flight: " + flightName +
                " | Route: " + source + " → " + destination +
                " | Price: ₹" + ticketPrice +
                " | Seats Available: " + availableSeats;
    }
}