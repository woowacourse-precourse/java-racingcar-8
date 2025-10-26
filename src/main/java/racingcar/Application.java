package racingcar;

import racingcar.controller.RacingCarController;
import racingcar.generator.NumberGenerator;
import racingcar.generator.RandomGenerator;
import racingcar.service.RacingCarService;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현

        NumberGenerator numberGenerator = new RandomGenerator();
        RacingCarController racingCarController = new RacingCarController(new RacingCarService(numberGenerator));

        racingCarController.gameStart();
    }
}
