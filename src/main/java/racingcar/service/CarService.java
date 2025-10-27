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

/**
 * 문자열 입력을 자동차 도메인 객체로 변환하는 로직을 담당한다.
 */
public class CarService {

    /**
     * 사용자 입력을 검증하고 자동차 목록을 생성한다.
     *
     * @param carNamesCsv CSV 문자열 형식의 자동차 이름
     * @return 생성된 자동차 목록
     */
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
