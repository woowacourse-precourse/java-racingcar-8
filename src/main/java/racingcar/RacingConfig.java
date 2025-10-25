package racingcar;

import racingcar.controller.RacingController;
import racingcar.domain.Delimiter;
import racingcar.domain.strategy.MoveStrategy;
import racingcar.domain.strategy.RandomMoveStrategy;
import racingcar.parser.BaseSeparatorParser;
import racingcar.parser.Parser;
import racingcar.utils.Validator;
import racingcar.view.ConsoleInput;
import racingcar.view.ConsoleOutput;
import racingcar.view.RacingGameResultFormatter;

public class RacingConfig {

    private static final Delimiter DELIMITER = Delimiter.comma();

    private RacingConfig() {
    }

    public static RacingController createCarFactory() {
        ConsoleInput consoleInput = new ConsoleInput(DELIMITER);
        ConsoleOutput consoleOutput = new ConsoleOutput();
        Parser parser = new BaseSeparatorParser(DELIMITER);
        MoveStrategy moveStrategy = new RandomMoveStrategy();
        RacingGameResultFormatter racingGameResultFormatter = new RacingGameResultFormatter(DELIMITER);
        Validator validator = new Validator(DELIMITER);
        return new RacingController(consoleInput, consoleOutput, parser, moveStrategy, racingGameResultFormatter, validator);
    }
}
