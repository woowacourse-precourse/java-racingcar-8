package racingcar.application;

import racingcar.domain.RacingGame;
import racingcar.domain.event.OneRoundFinishListener;
import racingcar.domain.number.NumberGenerator;
import racingcar.ui.InputView;
import racingcar.ui.OutputView;

import java.util.List;

public class GameMaster {
    private final CarNameParser carNameParser;
    private final RoundParser roundParser;

    private final InputView inputView;
    private final OutputView outputView;

    private final NumberGenerator numberGenerator;

    public GameMaster(CarNameParser carNameParser, RoundParser roundParser, InputView inputView, OutputView outputView, NumberGenerator numberGenerator) {
        this.carNameParser = carNameParser;
        this.roundParser = roundParser;
        this.inputView = inputView;
        this.outputView = outputView;
        this.numberGenerator = numberGenerator;
    }

    public void run() {
        String rawInputCarNames = inputView.readCarName();
        List<String> parsedCarNames = carNameParser.parse(rawInputCarNames);

        String rawInputRoundNumber = inputView.readRoundNumber();
        int parsedRoundNumber = roundParser.parse(rawInputRoundNumber);

        RacingGame racingGame = new RacingGame(parsedCarNames, parsedRoundNumber, numberGenerator);

        racingGame.addListener(outputView);
        racingGame.playGame();
        List<String> winnersNames = racingGame.getWinnersNames();

        outputView.printWinners(winnersNames);
    }
}
