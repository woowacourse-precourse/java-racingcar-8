package racingcar;

import racingcar.controller.RacingGame;
import racingcar.service.CarService;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현

        RacingGame racingGame = new RacingGame(new CarService());
        racingGame.run();
    }
}
