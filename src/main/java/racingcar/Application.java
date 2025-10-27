package racingcar;

import racingcar.adapter.random.MissionUtilsNumberGenerator;
import racingcar.app.RacingController;
import racingcar.view.ConsoleInput;
import racingcar.view.ConsoleOutput;

public class Application {
    public static void main(String[] args) {
        new RacingController(
                new ConsoleInput(), new ConsoleOutput(),
                new MissionUtilsNumberGenerator()
        ).run();
    }
}
