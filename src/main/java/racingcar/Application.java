package racingcar;

import racingcar.hexagon.inbound.RacingGame;

public class Application {
    public static void main(String[] args) {
        ApplicationConfig config = new ApplicationConfig();
        RacingGame racingGame = config.racingGame();

        racingGame.start();
    }
}
