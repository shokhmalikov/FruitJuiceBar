package decorator;

import juice.Juice;

public abstract class JuiceDecorator extends Juice {

    protected final Juice juice;

    public JuiceDecorator(Juice juice) {
        super(juice.getName(), juice.getPrice());
        this.juice = juice;
    }

    @Override
    public String getName() {
        return juice.getName();
    }

    @Override
    public double getPrice() {
        return juice.getPrice();
    }

    @Override
    public String getDescription() {
        return juice.getDescription();
    }
}
