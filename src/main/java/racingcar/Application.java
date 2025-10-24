package racingcar;

import racingcar.io.ConsoleInput;
import racingcar.io.ConsoleOutput;
import racingcar.io.Input;
import racingcar.io.Output;
import racingcar.simulator.Racing;

public class Application {
    public static void main(String[] args) {
        Input input = new ConsoleInput();
        Output output = new ConsoleOutput();
        Racing racing = new Racing();
        AppRunner runner = new AppRunner(input, output, racing);
        runner.run();
    }
}
