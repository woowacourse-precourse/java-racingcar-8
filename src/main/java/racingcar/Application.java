package racingcar;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;

public class Application {

    public static void main(String[] args) {
        Application app = new Application();
        app.execute();
    }

    private void execute() {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        RacingGameService game = new RacingGameService(new MissionUtilsRandomNumberGenerator());

        List<String> names = inputView.readCarNames();
        int attemptCount = inputView.readAttemptCount();

        Cars cars = game.prepareCars(names);
        startGame(game, cars, attemptCount, outputView);
    }

    private void startGame(RacingGameService game, Cars cars, int attemptCount, OutputView outputView) {
        game.play(attemptCount, cars, outputView);
    }
}
