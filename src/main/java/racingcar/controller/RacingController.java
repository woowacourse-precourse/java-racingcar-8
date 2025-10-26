package racingcar.controller;

import racingcar.domain.strategy.MoveStrategy;
import racingcar.domain.*;
import racingcar.parser.Parser;
import racingcar.utils.Validator;
import racingcar.view.ConsoleInput;
import racingcar.view.ConsoleOutput;
import racingcar.view.RacingGameResultFormatter;

import java.util.List;

public class RacingController {

    private final ConsoleInput consoleInput;
    private final ConsoleOutput consoleOutput;
    private final Parser parser;
    private final MoveStrategy moveStrategy;
    private final RacingGameResultFormatter racingGameResultFormatter;
    private final Validator validator;

    public RacingController(
            ConsoleInput consoleInput,
            ConsoleOutput consoleOutput,
            Parser parser,
            MoveStrategy moveStrategy,
            RacingGameResultFormatter racingGameResultFormatter,
            Validator validator
    ) {
        this.consoleInput = consoleInput;
        this.consoleOutput = consoleOutput;
        this.parser = parser;
        this.moveStrategy = moveStrategy;
        this.racingGameResultFormatter = racingGameResultFormatter;
        this.validator = validator;
    }

    public void run() {
        List<Car> cars = getCarsFromInput();
        int tryCount = getTryCountFromInput();
        RacingGame game = RacingGame.of(cars, moveStrategy);
        playGame(game, tryCount);
        announceWinners(game);
    }

    private List<Car> getCarsFromInput() {
        String carNamesInput = consoleInput.getCarNamesInput();
        validator.validateCarNames(carNamesInput);
        return parser.parse(carNamesInput);
    }

    private int getTryCountFromInput() {
        String tryCountInput = consoleInput.getTryCountInput();
        validator.validateTryCount(tryCountInput);
        return Integer.parseInt(tryCountInput);
    }

    private void playGame(RacingGame game, int tryCount) {
        for (int i = 0; i < tryCount; i++) {
            game.playRound();
            consoleOutput.printMessage(
                    racingGameResultFormatter.formatStep(game.getCars())
            );
        }
    }

    private void announceWinners(RacingGame game) {
        List<Car> cars = game.getCars();
        validator.validateEmptyCollections(cars);
        List<Car> winners = game.findWinners(cars);
        validator.validateEmptyCollections(winners);
        consoleOutput.printMessage(
                racingGameResultFormatter.formatWinners(winners)
        );
    }
}