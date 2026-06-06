import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        FlightManager flightManager = new FlightManager();
        PaymentManager paymentManager = new PaymentManager();
        FileManager fileManager = new FileManager();

        int bookingCounter = 1001;
        double totalRevenue = 0;

        while (true) {

            System.out.println("\n===== SKYBOOK FLIGHT BOOKING SYSTEM =====");
            System.out.println("1. View Available Flights");
            System.out.println("2. Book Flight");
            System.out.println("3. View Bookings");
            System.out.println("4. Cancel Booking");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    flightManager.viewFlights();
                    break;

                case 2:

                    System.out.print("Enter Passenger Name: ");
                    String name = sc.nextLine();

                    flightManager.viewFlights();

                    System.out.print("Enter Flight ID: ");
                    int flightId = sc.nextInt();

                    Flight flight =
                            flightManager.findFlight(flightId);

                    if (flight == null) {

                        System.out.println("Flight not found!");
                        break;
                    }

                    System.out.print("Enter Number of Seats: ");
                    int seats = sc.nextInt();
                    sc.nextLine();

                    if (seats > flight.getAvailableSeats()) {

                        System.out.println(
                                "Not enough seats available!");
                        break;
                    }

                    double amount =
                            paymentManager.calculatePayment(
                                    flight,
                                    seats);

                    System.out.print(
                            "Are you a student? (yes/no): ");

                    String student =
                            sc.nextLine();

                    if (student.equalsIgnoreCase("yes")) {

                        double discount =
                                amount * 0.10;

                        amount -= discount;

                        System.out.println(
                                "🎓 Student Discount Applied: ₹"
                                        + discount);
                    }

                    paymentManager.processPayment(amount);

                    totalRevenue += amount;

                    String pnr =
                            "SKY" +
                            (10000 +
                             (int)(Math.random() * 90000));

                    Booking booking =
                            new Booking(
                                    pnr,
                                    bookingCounter++,
                                    name,
                                    flight,
                                    seats,
                                    amount);

                    flightManager.addBooking(booking);

                    fileManager.saveBooking(booking);

                    System.out.println(
                            "\nBooking Successful ✅");

                    System.out.println(
                            "Booking ID: "
                                    + booking.getBookingId());

                    System.out.println(
                            "PNR Number: "
                                    + booking.getPnr());

                    booking.printBoardingPass();

                    break;

                case 3:

                    System.out.println(
                            "\n===== BOOKING DETAILS =====");

                    for (Booking b :
                            flightManager.getBookings()) {

                        System.out.println(b);
                    }

                    break;

                case 4:

                    System.out.print(
                            "Enter Booking ID: ");

                    int bookingId =
                            sc.nextInt();

                    if (flightManager.cancelBooking(
                            bookingId)) {

                        System.out.println(
                                "Booking Cancelled Successfully ✅");
                    }

                    else {

                        System.out.println(
                                "Booking Not Found!");
                    }

                    break;

                case 5:

                    System.out.println(
                            "\n===== SKYBOOK ANALYTICS =====");

                    System.out.println(
                            "Total Revenue Generated: ₹"
                                    + totalRevenue);

                    System.out.println(
                            "\nThank you for using SkyBook ✈️");

                    sc.close();
                    return;

                default:

                    System.out.println(
                            "Invalid Choice!");
            }
        }
    }
}