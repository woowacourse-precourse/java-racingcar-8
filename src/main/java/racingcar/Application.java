package racingcar;

import racingcar.controller.CarRacingController;
import racingcar.domain.RandomNumberGenerator;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현

        CarRacingController carRacingController = new CarRacingController(new RandomNumberGenerator());
        carRacingController.run();
    }
}
