package racingcar;

import racingcar.application.service.car.CarService;
import racingcar.application.service.game.GameService;
import racingcar.domain.car.NameRule;
import racingcar.infrastructure.GameRandom;
import racingcar.presentation.controller.GameController;

public class Application {
    private static void run() {
        GameRandom gameRandom = GameRandom.ofDefault();
        NameRule nameRule = NameRule.ofDefault();
        CarService carService = new CarService(nameRule);
        GameService gameService = new GameService(carService, gameRandom);
        GameController gameController = new GameController(gameService);

        gameController.runGame();
    }

    public static void main(String[] args) {
        run();
    }
}
