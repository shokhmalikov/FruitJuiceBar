package decorator.Enums;

public enum SweetnessLevel {

    LOW("Low Sweetness", 0.00),
    NORMAL("Normal Sweetness", 0.30),
    HIGH("High Sweetness", 0.50);

    private final String displayName;
    private final double priceAdjustment;

    SweetnessLevel(String displayName, double priceAdjustment) {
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
        return displayName + " ("
                + (priceAdjustment >= 0 ? "+$" : "-$")
                + String.format("%.2f", Math.abs(priceAdjustment))
                + ")";
    }

}


