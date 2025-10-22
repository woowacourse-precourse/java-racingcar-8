package racingcar;

import racingcar.config.RaceConfig;
import racingcar.controller.RaceController;

public class Application {
    public static void main(String[] args) {
        RaceConfig config = new RaceConfig();
        RaceController controller = config.raceController();

        controller.run();
    }
}
