package racingcar.presentation;

import java.util.List;
import racingcar.application.RacingCarGame;
import racingcar.domain.RacingCarManager;
import racingcar.domain.RacingCarSnapshot;
import racingcar.domain.RoundHistory;
import racingcar.domain.strategy.MoveStrategy;
import racingcar.domain.strategy.RandomMoveStrategy;
import racingcar.presentation.parser.Parser;
import racingcar.presentation.view.InputView;
import racingcar.presentation.view.OutputView;

public class RacingCarController {
    private final InputView inputView;

    private final OutputView outputView;
    private final Parser parser;

    public RacingCarController(InputView inputView, OutputView outputView, Parser parser) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.parser = parser;
    }

    public void run() {
        outputView.printInputCarNamesGuidance();
        String carNames = inputView.getCarNames();
        RacingCarManager gameManager = parser.carNamesToRacingCarManager(carNames);

        RacingCarGame game = RacingCarGame.from(gameManager);

        outputView.printInputRoundCountGuidance();
        String roundCount = inputView.getRoundCount();
        int rounds = parser.roundCountToInt(roundCount);

        MoveStrategy strategy = new RandomMoveStrategy();
        game.startRounds(rounds, strategy);

        List<RoundHistory> gameHistory = game.getGameHistory();
        outputView.printRoundResults(gameHistory);

        List<RacingCarSnapshot> winners = game.findWinners();
        outputView.printWinner(winners);

    }
}
