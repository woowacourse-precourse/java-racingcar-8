package racingcar.presentation.parser;

import java.util.Arrays;
import java.util.List;
import racingcar.domain.RacingCar;
import racingcar.domain.RacingCarManager;

public class StringDelimiterParser implements Parser {
    @Override
    public RacingCarManager parseCarNames(String input) {
        input = input.trim();
        String[] split = input.split(",");

        List<RacingCar> list = Arrays.stream(split)
                .map(RacingCar::from)
                .toList();

        return RacingCarManager.from(list);

    }

    @Override
    public int parseInt(String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자만 입력해야 합니다.");
        }
    }
}
