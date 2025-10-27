package racingcar;

import racingcar.controller.RacingController;
import racingcar.view.ConsoleInput;
import racingcar.view.ConsoleOutput;

public class Application {
    public static void main(String[] args) {
        RacingController controller =
                new RacingController(new ConsoleInput(), new ConsoleOutput());
        controller.run();

    }
}
