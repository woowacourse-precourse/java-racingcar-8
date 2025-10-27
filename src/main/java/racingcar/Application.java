package racingcar;

import racingcar.controller.RaceController;
import racingcar.domain.NumberSource;
import racingcar.io.ConsoleInput;
import racingcar.io.ConsoleOutput;
import racingcar.io.Input;
import racingcar.io.Output;
import racingcar.random.RandomsNumberSource;

public class Application {
    public static void main(String[] args) {
        Input input = new ConsoleInput();
        Output output = new ConsoleOutput();
        NumberSource numberSource = new RandomsNumberSource(0, 9);

        RaceController controller = new RaceController(input, output, numberSource);
        controller.run();
    }
}
