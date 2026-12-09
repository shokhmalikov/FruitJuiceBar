package decorator;

import decorator.Enums.IceLevel;
import juice.Juice;

public class IceDecorator extends JuiceDecorator {

    private final IceLevel iceLevel;

    public IceDecorator(Juice juice, IceLevel iceLevel) {
        super(juice);
        this.iceLevel = iceLevel;
    }

    @Override
    public String getName() {
        return juice.getName() + " (" + iceLevel.getDisplayName() + ")";
    }

    @Override
    public double getPrice() {
        return juice.getPrice() + iceLevel.getPriceAdjustment();
    }

    @Override
    public String getDescription() {
        return juice.getDescription() + ", Ice: " + iceLevel.getDisplayName();
    }
}