package juicefactory;

import juice.AppleJuice;
import juice.Juice;

public class AppleJuiceFactory extends JuiceFactory {

    @Override
    public Juice createJuice() {
        return new AppleJuice();
    }
}
