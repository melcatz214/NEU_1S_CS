
class OrderSystem {

    // Attributes
    private double totalPayment;
    private double amountPaid;
    private String paymentStatus;

    // Constructor
    public OrderSystem(double totalPayment) {
        this.totalPayment = totalPayment;
        this.amountPaid = 0;
        this.paymentStatus = "Unpaid";
    }

    // Method to make payment
    public void makePayment(double amount) {

        if (amount > 0) {
            amountPaid += amount;
        }

        if (amountPaid >= totalPayment) {
            paymentStatus = "Fully Paid";
        } else {
            paymentStatus = "Not Fully Paid";
        }
    }

    // Get total payment
    public double getTotalPayment() {
        return totalPayment;
    }

    // Get amount paid
    public double getAmountPaid() {
        return amountPaid;
    }

    // Get remaining balance
    public double getBalance() {
        return Math.max(0, totalPayment - amountPaid);
    }

    // Get payment status
    public String getPaymentStatus() {
        return paymentStatus;
    }

    // Check if fully paid
    public boolean isPaid() {
        return amountPaid >= totalPayment;
    }
}

// Main class
public class Main {
    public static void main(String[] args) {

        // Create an order with total payment of 1000
        OrderSystem order = new OrderSystem(1000);

        System.out.println("Total Payment: " + order.getTotalPayment());
        System.out.println("Amount Paid: " + order.getAmountPaid());
        System.out.println("Balance: " + order.getBalance());
        System.out.println("Payment Status: " + order.getPaymentStatus());

        System.out.println("\n--- First Payment ---");

        // Customer pays 500
        order.makePayment(500);

        System.out.println("Amount Paid: " + order.getAmountPaid());
        System.out.println("Balance: " + order.getBalance());
        System.out.println("Payment Status: " + order.getPaymentStatus());

        System.out.println("\n--- Second Payment ---");

        // Customer pays another 500
        order.makePayment(500);

        System.out.println("Amount Paid: " + order.getAmountPaid());
        System.out.println("Balance: " + order.getBalance());
        System.out.println("Payment Status: " + order.getPaymentStatus());

        System.out.println("Is Fully Paid? " + order.isPaid());
    }
}
