package racingcar;

import java.util.List;

public class RacingController {

    private final InputView inputView;
    private final OutputView outputView;

    public RacingController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
    }

    public void run() {
        List<String> carNames = inputView.readCarNames();
        int attemptCount = inputView.readAttemptCount();

        RacingGame game = new RacingGame(carNames);
        playGame(game, attemptCount);
        announceWinners(game);
    }

    private void playGame(RacingGame game, int attemptCount) {
        outputView.printResultHeader();
        for (int i = 0; i < attemptCount; i++) {
            game.playRound();
            outputView.printRoundResult(game.getCars());
        }
    }

    private void announceWinners(RacingGame game) {
        List<String> winners = game.getWinners();
        outputView.printWinners(winners);
    }
}