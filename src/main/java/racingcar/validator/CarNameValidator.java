package racingcar.validator;

import java.util.List;
import racingcar.model.Car;

public class CarNameValidator {

    private static final int MAX_LENGTH = 5;
    private static final String LENGTH_EXCEPTION_MESSAGE = "이름은 5자를 넘을 수 없습니다.";
    private static final String BLANK_EXCEPTION_MESSAGE = "이름은 빈칸일 수 없습니다.";

    private CarNameValidator() {}

    public static void validateLength(List<Car> cars) {
        boolean hasInvalidLength = cars.stream()
                .anyMatch(car -> car.getName().trim().length() > MAX_LENGTH);

        if (hasInvalidLength) {
            throw new IllegalArgumentException(LENGTH_EXCEPTION_MESSAGE);
        }
    }

    public static void validateBlank(List<Car> cars) {
        boolean hasInvalidName = cars.stream()
                .anyMatch(car -> car.getName().isBlank());

        if (hasInvalidName) {
            throw new IllegalArgumentException(BLANK_EXCEPTION_MESSAGE);
        }
    }
}
