package customization;
import decorator.Enums.IceLevel;
import decorator.Enums.JuiceSize;
import decorator.Enums.SweetnessLevel;
import juice.Juice;

public class CustomizationService {

    public void validateJuice(Juice juice) {
        if (juice == null) {
            throw new CustomizationException(
                    "Juice cannot be null."
            );
        }
    }

    public void validateSize(JuiceSize size) {
        if (size == null) {
            throw new CustomizationException(
                    "Juice size cannot be null."
            );
        }
    }

    public void validateSweetness(SweetnessLevel sweetness) {
        if (sweetness == null) {
            throw new CustomizationException(
                    "Sweetness level cannot be null."
            );
        }
    }

    public void validateIceLevel(IceLevel iceLevel) {
        if (iceLevel == null) {
            throw new CustomizationException(
                    "Ice level cannot be null."
            );
        }
    }
}


