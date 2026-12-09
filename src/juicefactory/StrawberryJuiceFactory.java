package juicefactory;

import juice.Juice;
import juice.StrawberryJuice;

public class StrawberryJuiceFactory extends JuiceFactory {

    @Override
    public Juice createJuice() {
        return new StrawberryJuice();
    }
}
