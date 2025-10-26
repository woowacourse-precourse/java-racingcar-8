package racingcar.View;

public class ConsoleView {
    private final ConsoleInput input;
    private final ConsoleOutput output;

    public ConsoleView(ConsoleInput input, ConsoleOutput output) {
        this.input = input;
        this.output = output;
    }

    public String printAndGetInput(String message) {
        output.printText(message + System.lineSeparator());
        return input.readText();
    }
}
