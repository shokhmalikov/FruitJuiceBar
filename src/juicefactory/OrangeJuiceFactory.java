package juicefactory;

import juice.Juice;
import juice.OrangeJuice;

public class OrangeJuiceFactory extends JuiceFactory {

    @Override
    public Juice createJuice() {
        return new OrangeJuice();
    }
}
