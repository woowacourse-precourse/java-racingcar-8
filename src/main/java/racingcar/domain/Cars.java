package racingcar.domain;

import java.util.Arrays;
import java.util.List;
import racingcar.dto.CarStatusDto;

public class Cars {
    private static final String DELIMITER_COMMA = ",";

    private final List<Car> cars;

    private Cars(List<Car> cars) {
        validateDuplicated(cars);
        this.cars = cars;
    }

    public static Cars from(String inputText) {
        validateFormat(inputText);
        return new Cars(Arrays.stream(splitNamesByDelimiter(inputText))
                .map(String::trim)
                .map(Car::new)
                .toList()
        );
    }

        private static String[] splitNamesByDelimiter(String inputText) {
        return inputText.split(DELIMITER_COMMA);
    }

    private static void validateFormat(String inputText) {
        if (inputText == null) {
            throw new IllegalArgumentException();
        }
    }

    private void validateDuplicated(List<Car> cars) {
        if (cars.stream()
                .map(car -> car.getCarStatus().name())
                .distinct()
                .count() != cars.size()) {
            throw new IllegalArgumentException();
        }
    }

    public void tryMoveAll() {
        cars.forEach(Car::tryMove);
    }

    public List<Car> getCars() {
        return cars;
    }

    public List<CarStatusDto> getCarStatuses() {
        return this.cars.stream()
                .map(Car::getCarStatus)
                .toList();
    }
}
