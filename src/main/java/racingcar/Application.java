package racingcar;

import racingcar.io.ConsoleInput;
import racingcar.io.ConsoleOutput;
import racingcar.io.Input;
import racingcar.io.Output;

public class Application {
    public static void main(String[] args) {
        Input input = new ConsoleInput();
        Output output = new ConsoleOutput();
        AppRunner runner = new AppRunner(input, output);
        runner.run();
    }
}
