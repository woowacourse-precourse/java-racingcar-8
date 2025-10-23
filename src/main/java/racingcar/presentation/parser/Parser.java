package racingcar.presentation.parser;

import racingcar.domain.RacingCarManager;

public interface Parser {
    RacingCarManager parseCarNames(String input);

    int parseInt(String input);
}
