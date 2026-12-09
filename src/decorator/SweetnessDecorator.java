package decorator;

import decorator.Enums.SweetnessLevel;
import juice.Juice;

public class SweetnessDecorator extends JuiceDecorator {

    private final SweetnessLevel sweetnessLevel;

    public SweetnessDecorator(
            Juice juice,
            SweetnessLevel sweetnessLevel) {

        super(juice);
        this.sweetnessLevel = sweetnessLevel;
    }

    @Override
    public String getName() {
        return juice.getName() + " (" + sweetnessLevel.getDisplayName() + ")";
    }

    @Override
    public double getPrice() {
        return juice.getPrice() + sweetnessLevel.getPriceAdjustment();
    }

    @Override
    public String getDescription() {
        return juice.getDescription()
                + ", Sweetness: " + sweetnessLevel.getDisplayName();
    }
}