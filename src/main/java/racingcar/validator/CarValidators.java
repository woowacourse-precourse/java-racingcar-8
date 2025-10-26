package racingcar.validator;

import java.util.List;
import racingcar.constant.Constants;
import racingcar.error.Error;

public class CarValidators {
    public static boolean checkOverLength(String carName) {
        if (carName.length() > Constants.MAX_NAME_LENGTH) {
            throw new IllegalArgumentException(Error.OVER_LENGTH.getMessage());
        }
        return true;
    }


    public static boolean checkName(String name) {
        if (!name.matches(Constants.NAME_REGEX)) {
            throw new IllegalArgumentException(Error.BREAK_NAME_REGULAR.getMessage());
        }
        return true;
    }

    public static boolean checkPlayCount(int count) {
        if (count > Constants.MAX_GAME_COUNT || count < Constants.MIN_GAME_COUNT) {
            throw new IllegalArgumentException(Error.OVER_PLAY_COUNT.getMessage());
        }
        return true;
    }

    public static boolean checkCarCount(List<String> carNames) {
        if (carNames.size() > Constants.MAX_CAR_COUNT || carNames.size() < Constants.MIN_CAR_COUNT) {
            throw new IllegalArgumentException(Error.OVER_CAR_COUNT.getMessage());
        }
        return true;
    }

    public static boolean checkDuplication(List<String> carNames) {
        if (carNames.size() != carNames.stream().distinct().count()) {
            throw new IllegalArgumentException(Error.DUPLICATE_NAME.getMessage());
        }
        return true;
    }
}
