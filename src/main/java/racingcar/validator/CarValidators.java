package racingcar.validator;

import java.util.List;
import racingcar.constant.Constants;
import racingcar.model.Car;

public class CarValidators {
    public static boolean checkOverLength(String carName) {
        if (carName.length() > Constants.MAX_NAME_LENGTH) {
            throw new IllegalArgumentException();
        }
        return true;
    }


    public static boolean checkName(String name) {
        if (!name.matches(Constants.NAME_REGEX)) {
            throw new IllegalArgumentException();
        }
        return true;
    }

    public static boolean checkPlayCount(int count) {
        if (count > Constants.MAX_GAME_COUNT || count < Constants.MIN_GAME_COUNT) {
            throw new IllegalArgumentException();
        }
        return true;
    }

    public static boolean checkCarCount(List<Car> cars) {
        if (cars.size() > Constants.MAX_CAR_COUNT || cars.size() < Constants.MIN_CAR_COUNT) {
            throw new IllegalArgumentException();
        }
        return true;
    }

    public static boolean checkDuplication(List<String> carNames) {
        if (carNames.size() != carNames.stream().distinct().count()) {
            throw new IllegalArgumentException();
        }
        return true;
    }
}
