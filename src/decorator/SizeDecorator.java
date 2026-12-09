
package decorator;

import decorator.Enums.JuiceSize;
import juice.Juice;

public class SizeDecorator extends JuiceDecorator {

    private final JuiceSize size;

    public SizeDecorator(Juice juice, JuiceSize size) {
        super(juice);
        this.size = size;
    }

    @Override
    public String getName() {
        return juice.getName() + " (" + size.getDisplayName() + ")";
    }

    @Override
    public double getPrice() {
        return juice.getPrice() + size.getPriceAdjustment();
    }

    @Override
    public String getDescription() {
        return juice.getDescription() + ", Size: " + size.getDisplayName();
    }
}
