package juicefactory;

import juice.Juice;
import juice.WatermelonJuice;

public class WatermelonJuiceFactory extends JuiceFactory {

    @Override
    public Juice createJuice() {
        return new WatermelonJuice();
    }
}
