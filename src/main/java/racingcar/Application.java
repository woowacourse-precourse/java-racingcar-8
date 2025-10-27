package racingcar;
import racingcar.controller.RacingGameController;
import racingcar.domain.Car;

import java.util.ArrayList;
import java.util.List;

public class Application {
    public static void main(String[] args) {

        RacingGameController controller = new RacingGameController();
        controller.run();
    }
}
