
package decorator.Enums;

public enum IceLevel {

    NO_ICE("No Ice", 0.00),
    NORMAL("Normal Ice", 0.20),
    EXTRA_ICE("Extra Ice", 0.40);

    private final String displayName;
    private final double priceAdjustment;

    IceLevel(String displayName, double priceAdjustment) {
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

