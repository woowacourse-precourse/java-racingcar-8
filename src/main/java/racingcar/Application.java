package racingcar;

import racingcar.controller.RacingGame;
import racingcar.service.CarService;

public class Application {
    public static void main(String[] args) {
        RacingGame racingGame = new RacingGame(new CarService());
        racingGame.run();
    }
}
