package racingcar;

import java.util.List;

public class Cars {
    private static final int MIN_CAR_COUNT = 2;
    private static final int MAX_CAR_COUNT = 10;

    private final List<Car> cars;

    private Cars(final List<Car> cars) {
        validate(cars);
        this.cars = cars;
    }

    public static Cars of(final List<Car> cars) {
        return new Cars(cars);
    }

    private static void validate(List<Car> cars) {
        if (cars.size() < MIN_CAR_COUNT) {
            throw new IllegalArgumentException("경주를 하기 위해서는 자동차가 최소 2대 이상 있어야해요.");
        }
        if (cars.size() > MAX_CAR_COUNT) {
            throw new IllegalArgumentException("자동차는 최대 10대까지 생성할 수 있어요.");
        }
    }

    public List<Car> getCars() {
        return cars;
    }
}
