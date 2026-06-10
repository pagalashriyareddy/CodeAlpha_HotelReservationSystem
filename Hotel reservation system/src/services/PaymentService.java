package services;

public class PaymentService {
    
    public boolean processPayment(double amount, String paymentMethod) {
        System.out.println("Processing payment of $" + amount + " via " + paymentMethod + "...");
        // Simulating a network delay
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("Payment Successful!");
        return true;
    }
}
