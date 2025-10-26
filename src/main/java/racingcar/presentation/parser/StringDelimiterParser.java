package racingcar.presentation.parser;

import java.util.Arrays;
import java.util.List;
import racingcar.constants.ExceptionMessage;
import racingcar.domain.RacingCar;
import racingcar.domain.RacingCarManager;

public class StringDelimiterParser implements Parser {
    private static final String DEFAULT_DELIMITER = ",";

    @Override
    public RacingCarManager carNamesToRacingCarManager(String carNames) {
        carNames = carNames.trim();
        String[] split = carNames.split(DEFAULT_DELIMITER);

        List<RacingCar> list = toRacingCars(split);

        return RacingCarManager.from(list);

    }

    @Override
    public int roundCountToInt(String roundCount) {
        try {
            return Integer.parseInt(roundCount);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ExceptionMessage.INVALID_ROUND_COUNT_FORMAT.getMessage());
        }
    }

    private List<RacingCar> toRacingCars(String[] split) {
        return Arrays.stream(split)
                .map(RacingCar::from)
                .toList();
    }
}
