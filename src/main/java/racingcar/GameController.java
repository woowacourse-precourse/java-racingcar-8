package racingcar;

import java.util.List;

public class GameController {
    private final InputView inputView;
    private final OutputView outputView;

    public GameController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
    }

    public void run() {
        List<String> carNames = inputView.readCarNames();
        int roundCount = inputView.readRoundCount();

        RacingGame game = new RacingGame(carNames);

        playGame(game, roundCount);
        announceWinners(game);
    }

    private void playGame(RacingGame game, int roundCount) {
        outputView.printResultHeader();
        for (int i = 0; i < roundCount; i++) {
            playRound(game);
        }
    }

    private void playRound(RacingGame game) {
        game.playRound();
        outputView.printRoundResult(game.getCars());
    }

    private void announceWinners(RacingGame game) {
        List<String> winners = game.getWinners();
        outputView.printWinners(winners);
    }
}