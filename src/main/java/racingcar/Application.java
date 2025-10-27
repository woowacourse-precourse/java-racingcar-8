package racingcar;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;

public class Application {

    public static void main(String[] args) {
        Application app = new Application();
        app.execute();
    }

    private void execute() {
        try {
            InputView inputView = new InputView();
            OutputView outputView = new OutputView();
            RacingGameService game = new RacingGameService(new MissionUtilsRandomNumberGenerator());

            List<String> names = inputView.readCarNames();
            int attemptCount = inputView.readAttemptCount();

            Cars cars = game.prepareCars(names);
            startGame(game, cars, attemptCount, outputView);
        } catch (IllegalArgumentException e) {
            handleException(e);
        } finally {
            Console.close();
        }
    }

    private void startGame(RacingGameService game, Cars cars, int attemptCount, OutputView outputView) {
        game.play(attemptCount, cars, outputView);
    }

    private void handleException(IllegalArgumentException e) {
        System.out.println(e.getMessage());
    }
}
