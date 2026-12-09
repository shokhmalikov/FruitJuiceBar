package customization;
import java.util.Stack;

public class CustomizationHistory {

    private final Stack<CustomizationCommand> history;

    public CustomizationHistory() {
        this.history = new Stack<>();
    }

    public void executeCommand(CustomizationCommand command) {

        if (command == null) {
            throw new IllegalArgumentException(
                    "Command cannot be null."
            );
        }

        command.execute();
        history.push(command);
    }

    public void undoLastCommand() {

        if (!history.isEmpty()) {
            CustomizationCommand command = history.pop();
            command.undo();
        }
    }

    public boolean canUndo() {
        return !history.isEmpty();
    }
}

