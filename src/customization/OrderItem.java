package customization;
import juice.Juice;

public class OrderItem {

    private Juice juice;
    private int quantity;
    private final CustomizationHistory customizationHistory;

    public OrderItem(Juice juice, int quantity) {

        if (juice == null) {
            throw new IllegalArgumentException(
                    "Juice cannot be null."
            );
        }

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                    "Quantity must be greater than zero."
            );
        }

        this.juice = juice;
        this.quantity = quantity;
        this.customizationHistory = new CustomizationHistory();
    }

    public Juice getJuice() {
        return juice;
    }

    public void setJuice(Juice juice) {
        if (juice == null) {
            throw new IllegalArgumentException(
                    "Juice cannot be null."
            );
        }

        this.juice = juice;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException(
                    "Quantity must be greater than zero."
            );
        }

        this.quantity = quantity;
    }

    public double getSubtotal() {
        return juice.getPrice() * quantity;
    }

    public CustomizationHistory getCustomizationHistory() {
        return customizationHistory;
    }
}

