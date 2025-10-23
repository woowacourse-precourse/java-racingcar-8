package racingcar.presentation.parser;

import racingcar.domain.RacingCarManager;

public interface Parser {
    RacingCarManager carNamesToRacingCarManager(String carNames);

    int roundCountToInt(String roundCount);
}
