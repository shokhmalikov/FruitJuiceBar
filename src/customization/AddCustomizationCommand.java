package customization;

import juice.Juice;

public class AddCustomizationCommand implements CustomizationCommand {

    private final OrderItem orderItem;
    private final Juice newJuice;
    private Juice previousJuice;

    public AddCustomizationCommand(OrderItem orderItem, Juice newJuice) {

        if (orderItem == null || newJuice == null) {
            throw new IllegalArgumentException(
                    "Order item and new juice cannot be null."
            );
        }

        this.orderItem = orderItem;
        this.newJuice = newJuice;
    }

    @Override
    public void execute() {
        previousJuice = orderItem.getJuice();
        orderItem.setJuice(newJuice);
    }

    @Override
    public void undo() {
        if (previousJuice == null) {
            throw new IllegalStateException(
                    "Command has not been executed."
            );
        }

        orderItem.setJuice(previousJuice);
        previousJuice = null;
    }
}

