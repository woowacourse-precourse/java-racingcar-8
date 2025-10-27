package racingcar;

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

        RacingCars racingCars = game.prepareCars(names);
        startGame(game, racingCars, attemptCount, outputView);
    }

    private void startGame(RacingGameService game, RacingCars racingCars, int attemptCount, OutputView outputView) {
        game.play(attemptCount, racingCars, outputView);
    }
}
