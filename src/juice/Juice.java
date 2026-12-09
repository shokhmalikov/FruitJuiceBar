package juice;

public abstract class Juice {

    private final String name;
    private final double basePrice;

    protected Juice(String name, double basePrice) {
        this.name = name;
        this.basePrice = basePrice;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return basePrice;
    }

    public String getDescription() {
        return name;
    }
}

