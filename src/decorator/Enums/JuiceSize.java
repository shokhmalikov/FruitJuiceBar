
package decorator.Enums;

public enum JuiceSize {

    SMALL("Small", -0.50),
    MEDIUM("Medium", 0.00),
    LARGE("Large", 1.00);

    private final String displayName;
    private final double priceAdjustment;

    JuiceSize(String displayName, double priceAdjustment) {
        this.displayName = displayName;
        this.priceAdjustment = priceAdjustment;
    }

    public String getDisplayName() {
        return displayName;
    }

    public double getPriceAdjustment() {
        return priceAdjustment;
    }

    @Override
    public String toString() {
        return displayName;
    }
}


