package racingcar.controller;

import racingcar.service.RacingGame;
import racingcar.util.Parser;
import racingcar.util.Spliter;
import racingcar.util.Validator;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class RacingCarController {
    private final InputView inputView;
    private final Spliter spliter;
    private final Parser parser;
    private final Validator validator;
    private final OutputView outputView;

    private RacingGame racingGame;
    private long trialCount;

    public RacingCarController() {
        this.inputView = new InputView();
        this.spliter = new Spliter();
        this.parser = new Parser();
        this.validator = new Validator();
        this.outputView = new OutputView();
    }

    private void init() {
        String carNamesInput = inputView.getCarNames();
        String trialCountInput = inputView.getTrialCount();

        List<String> carNames = spliter.splitCarNames(carNamesInput);
        long parsedTrialCount = parser.parseTrialCount(trialCountInput);

        validator.validateCarName(carNames);
        validator.validateTrialCount(parsedTrialCount);

        this.racingGame = new RacingGame(carNames);
        this.trialCount = parsedTrialCount;
    }

    public void run() {
        init();
        outputView.printResultHeader();
        for (int i = 0; i < trialCount; i++) {
            racingGame.playOneRound();
            outputView.printRoundResult(racingGame.getRoundResult());
        }

        outputView.printWinners(racingGame.getWinnerResult());
    }
}
