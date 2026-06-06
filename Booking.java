public class Booking {

    private String pnr;
    private int bookingId;
    private String passengerName;
    private Flight flight;
    private int numberOfSeats;
    private double totalAmount;

    public Booking(String pnr,
                   int bookingId,
                   String passengerName,
                   Flight flight,
                   int numberOfSeats,
                   double totalAmount) {

        this.pnr = pnr;
        this.bookingId = bookingId;
        this.passengerName = passengerName;
        this.flight = flight;
        this.numberOfSeats = numberOfSeats;
        this.totalAmount = totalAmount;
    }

    public String getPnr() {
        return pnr;
    }

    public int getBookingId() {
        return bookingId;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public Flight getFlight() {
        return flight;
    }

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void printBoardingPass() {

        System.out.println("\n====================================");
        System.out.println("         SKYBOOK AIRLINES");
        System.out.println("====================================");
        System.out.println("PNR          : " + pnr);
        System.out.println("Passenger    : " + passengerName);
        System.out.println("Flight       : " +
                flight.getFlightName());
        System.out.println("Route        : " +
                flight.getSource() +
                " -> " +
                flight.getDestination());
        System.out.println("Seats Booked : " +
                numberOfSeats);
        System.out.println("Amount Paid  : ₹" +
                totalAmount);
        System.out.println("====================================");
    }

    @Override
    public String toString() {

        return "\nPNR: " + pnr +
                "\nBooking ID: " + bookingId +
                "\nPassenger: " + passengerName +
                "\nFlight: " + flight.getFlightName() +
                "\nRoute: " +
                flight.getSource() +
                " -> " +
                flight.getDestination() +
                "\nSeats: " + numberOfSeats +
                "\nAmount: ₹" + totalAmount +
                "\n----------------------------";
    }
}