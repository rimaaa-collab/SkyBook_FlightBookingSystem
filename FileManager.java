import java.io.FileWriter;
import java.io.IOException;

public class FileManager {

    public void saveBooking(Booking booking) {

        try {

            FileWriter writer =
                    new FileWriter(
                            "flight_bookings.txt",
                            true);

            writer.write(
                    "Booking ID: "
                            + booking.getBookingId()
                            + "\n");

            writer.write(
                    "Passenger Name: "
                            + booking.getPassengerName()
                            + "\n");

            writer.write(
                    "Flight: "
                            + booking.getFlight()
                            .getFlightName()
                            + "\n");

            writer.write(
                    "Route: "
                            + booking.getFlight()
                            .getSource()
                            + " -> "
                            + booking.getFlight()
                            .getDestination()
                            + "\n");

            writer.write(
                    "Seats Booked: "
                            + booking.getNumberOfSeats()
                            + "\n");

            writer.write(
                    "Total Amount: ₹"
                            + booking.getTotalAmount()
                            + "\n");

            writer.write(
                    "====================================\n");

            writer.close();

        } catch (IOException e) {

            System.out.println(
                    "Error saving booking details.");
        }
    }
}