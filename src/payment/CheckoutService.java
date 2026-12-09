package payment;
import customization.Order;

public class CheckoutService {

    public Payment checkout(Order order, PaymentMethod method) {

        if (order == null) {
            throw new IllegalArgumentException(
                    "Order cannot be null."
            );
        }

        if (order.isEmpty()) {
            throw new IllegalArgumentException(
                    "Cannot checkout an empty order."
            );
        }

        if (method == null) {
            throw new IllegalArgumentException(
                    "Payment method cannot be null."
            );
        }

        double total = order.calculateTotal();

        Payment payment = new Payment(total, method);

        payment.processPayment();

        return payment;
    }
}

