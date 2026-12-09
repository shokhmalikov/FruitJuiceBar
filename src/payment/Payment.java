package payment;

import java.time.LocalDateTime;

public class Payment {

    private final double amount;
    private final PaymentMethod paymentMethod;
    private final LocalDateTime paymentDate;
    private boolean successful;

    public Payment(double amount, PaymentMethod paymentMethod) {
        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Payment amount must be greater than zero."
            );
        }

        if (paymentMethod == null) {
            throw new IllegalArgumentException(
                    "Payment method cannot be null."
            );
        }

        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.paymentDate = LocalDateTime.now();
        this.successful = false;
    }

    public double getAmount() {
        return amount;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public LocalDateTime getPaymentDate() {
        return paymentDate;
    }

    public boolean isSuccessful() {
        return successful;
    }

    public void processPayment() {
        successful = true;
    }
}

