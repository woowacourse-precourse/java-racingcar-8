package racingcar;

import racingcar.Controller.RacingCarGameController;

public class Application {
    public static void main(String[] args) {
        RacingCarGameController gameController = new RacingCarGameController();
        gameController.play();
    }
}
