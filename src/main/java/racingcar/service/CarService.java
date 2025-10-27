package racingcar.service;

import racingcar.model.Car;
import racingcar.util.CsvUtil;
import racingcar.validator.StringValidator;

import java.util.List;

import static racingcar.exception.RacingcarException.BLANK_CAR_NAME;
import static racingcar.exception.RacingcarException.EMPTY_CAR_NAMES;
import static racingcar.util.ListUtil.filterEmptyElements;
import static racingcar.util.ListUtil.trimElements;
import static racingcar.validator.CommonValidator.requireNonEmptyList;

public class CarService {

    public List<Car> parseCars(String carNamesCsv) {
        StringValidator.requireNonBlank(carNamesCsv, BLANK_CAR_NAME.getMessage());

        List<String> cars = getCarNames(carNamesCsv);

        cars = filterEmptyElements(cars);
        requireNonEmptyList(cars, EMPTY_CAR_NAMES.getMessage());

        return getCars(cars);
    }

    private List<String> getCarNames(String carNames) {
        List<String> cars = CsvUtil.convertCsvToList(carNames);
        return trimElements(cars);
    }

    private List<Car> getCars(List<String> cars) {
        return cars.stream()
                .map(Car::of)
                .toList();
    }
}
