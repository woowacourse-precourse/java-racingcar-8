package racingcar;

import racingcar.application.RacingGame;
import racingcar.view.ConsoleInputView;
import racingcar.view.ConsoleOutputView;

public class Application {
    public static void main(String[] args) {
        RacingGame game = new RacingGame(new ConsoleInputView(), new ConsoleOutputView());
        game.run();
    }
}
