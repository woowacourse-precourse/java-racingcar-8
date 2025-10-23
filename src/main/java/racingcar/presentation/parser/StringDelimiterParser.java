package racingcar.presentation.parser;

import java.util.Arrays;
import java.util.List;
import racingcar.domain.RacingCar;
import racingcar.domain.RacingCarManager;

public class StringDelimiterParser implements Parser {
    @Override
    public RacingCarManager carNamesToRacingCarManager(String carNames) {
        carNames = carNames.trim();
        String[] split = carNames.split(",");

        List<RacingCar> list = Arrays.stream(split)
                .map(RacingCar::from)
                .toList();

        return RacingCarManager.from(list);

    }

    @Override
    public int roundCountToInt(String roundCount) {
        try {
            return Integer.parseInt(roundCount);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자만 입력해야 합니다.");
        }
    }
}
