public class PaymentManager {

    public double calculatePayment(
            Flight flight,
            int numberOfSeats) {

        return flight.getTicketPrice()
                * numberOfSeats;
    }

    public void processPayment(
            double amount) {

        System.out.println(
                "\n===== PAYMENT DETAILS =====");

        System.out.println(
                "Total Amount: ₹" + amount);

        System.out.println(
                "Payment Successful ✅");
    }
}