package racingcar;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        Validator validator = new Validator();

        String carNames = inputView.readCarNames();
        validator.validateCarNames(carNames);

        String roundCountInput = inputView.readRoundCount();
        int roundCount = validator.validateRoundCount(roundCountInput);

        RacingGame game = new RacingGame(carNames);

        outputView.printResultStart();
        for (int i = 0; i < roundCount; i++) {
            game.playRound();
            outputView.printRoundResult(game.getCars());
        }

        WinnerCalculator calculator = new WinnerCalculator();
        List<String> winners = calculator.findWinners(game.getCars());
        outputView.printWinners(winners);
    }
}
