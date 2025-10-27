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
        List<String> carNames = readCarNames();
        int racingCount = inputView.readRacingCount();

        playGame(carNames, racingCount);
    }

    private List<String> readCarNames() {
        String input = inputView.readCarNames();
        CarNameParser parser = new CarNameParser();
        return parser.parse(input);
    }

    private void playGame(List<String> carNames, int racingCount) {
        RacingGame game = new RacingGame(carNames);
        outputView.printResultHeader();

        playRounds(game, racingCount);
        announceWinners(game);
    }

    private void playRounds(RacingGame game, int racingCount) {
        for (int i = 0; i < racingCount; i++) {
            game.playRound();
            outputView.printRoundResult(game.getCars());
        }
    }

    private void announceWinners(RacingGame game) {
        List<String> winners = game.findWinners();
        outputView.printWinners(winners);
    }
}
