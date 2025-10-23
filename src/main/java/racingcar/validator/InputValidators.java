package racingcar.validator;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import racingcar.constant.RacingCarConstants;

public class InputValidators {
    public boolean isNonEmpty(String input) {
        if (input.isEmpty()) {
            throw new IllegalArgumentException();
        }
        return true;
    }

    public boolean isNumeric(String input) {
        if (!input.matches(RacingCarConstants.NUMERIC_REGEX)) {
            throw new IllegalArgumentException();
        }
        return true;
    }

    public boolean isOverLength(String carName) {
        if (carName.length() > RacingCarConstants.MAX_NAME_LENGTH) {
            throw new IllegalArgumentException();
        }
        return true;
    }


    public boolean isValidCarName(String carName) {
        if (!carName.matches(RacingCarConstants.NAME_REGEX)) {
            throw new IllegalArgumentException();
        }
        return true;
    }

    public boolean checkPlayCount(int count) {
        if (count > RacingCarConstants.MAX_GAME_COUNT || count < RacingCarConstants.MIN_GAME_COUNT) {
            throw new IllegalArgumentException();
        }
        return true;
    }

    public boolean checkNameCount(List<String> carNames) {
        if (carNames.size() > RacingCarConstants.MAX_NAME_COUNT
                || carNames.size() < RacingCarConstants.MIN_NAME_COUNT) {
            throw new IllegalArgumentException();
        }
        return true;
    }
}
