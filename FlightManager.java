import java.util.ArrayList;

public class FlightManager {

    private ArrayList<Flight> flights;
    private ArrayList<Booking> bookings;

    public FlightManager() {

        flights = new ArrayList<>();
        bookings = new ArrayList<>();

        flights.add(new Flight(
                101,
                "IndiGo 6E101",
                "Delhi",
                "Mumbai",
                4500,
                50));

        flights.add(new Flight(
                102,
                "Air India AI202",
                "Kolkata",
                "Bangalore",
                5500,
                40));

        flights.add(new Flight(
                103,
                "Vistara UK303",
                "Delhi",
                "Hyderabad",
                5000,
                35));

        flights.add(new Flight(
                104,
                "SpiceJet SG404",
                "Chennai",
                "Mumbai",
                4000,
                30));
    }

    public void viewFlights() {

        System.out.println("\n===== AVAILABLE FLIGHTS =====");

        for (Flight flight : flights) {

            if (flight.getAvailableSeats() > 0) {
                System.out.println(flight);
            }
        }
    }

    public Flight findFlight(int flightId) {

        for (Flight flight : flights) {

            if (flight.getFlightId() == flightId) {
                return flight;
            }
        }

        return null;
    }

    public void addBooking(Booking booking) {

        bookings.add(booking);

        Flight flight = booking.getFlight();

        flight.setAvailableSeats(
                flight.getAvailableSeats()
                        - booking.getNumberOfSeats());
    }

    public ArrayList<Booking> getBookings() {

        return bookings;
    }

    public boolean cancelBooking(int bookingId) {

        for (Booking booking : bookings) {

            if (booking.getBookingId() == bookingId) {

                Flight flight = booking.getFlight();

                flight.setAvailableSeats(
                        flight.getAvailableSeats()
                                + booking.getNumberOfSeats());

                bookings.remove(booking);

                return true;
            }
        }

        return false;
    }
}