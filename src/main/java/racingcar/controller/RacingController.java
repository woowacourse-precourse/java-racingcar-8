package racingcar.controller;

import racingcar.model.Car;
import racingcar.model.RacingGame;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class RacingController {
    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();

    public void run() {
        List<String> names = inputView.readCarNames();
        int roundCount = inputView.readRoundCount();

        RacingGame game = RacingGame.createGame(names, roundCount);

        outputView.printGameResultMessage();

        for (int currentRound = 0; currentRound < roundCount; currentRound++) {
            game.playRound();
            outputView.printRoundResult(game.getCars());
        }

        List<Car> winners = game.getWinners();
        outputView.printWinners(winners);
    }

    public void run_with_realTime() {
        List<String> names = inputView.readCarNames();
        int roundCount = inputView.readRoundCount();

        RacingGame game = RacingGame.createGame(names, roundCount);

        outputView.printGameResultMessage();

        for (int currentRound = 0; currentRound < roundCount; currentRound++) {
            game.playRound();
            outputView.printRoundResultWithRealTime(game.getCars(), currentRound, roundCount);
            outputView.printLeads(game.getLeads());
        }

        List<Car> winners = game.getWinners();
        outputView.printWinners(winners);
    }
}
