package racingcar;

import racingcar.strategy.RandomMovementStrategy;

public class Application {
    public static void main(String[] args) {
        RacingController controller = new RacingController(new RandomMovementStrategy());
        controller.start();
    }
}
