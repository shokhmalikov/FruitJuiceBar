package juicefactory;

import juice.Juice;
import juice.MangoJuice;

public class MangoJuiceFactory extends JuiceFactory {

    @Override
    public Juice createJuice() {
        return new MangoJuice();
    }
}
