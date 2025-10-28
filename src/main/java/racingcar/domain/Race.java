package racingcar.domain;

import java.util.*;

import static racingcar.config.AppConfig.car;

public class Race {
    private List<Car> cars;
    private Integer tryNumber;

    public Race(List<Car> cars, Integer tryNumber) {
        if (cars == null || cars.isEmpty()) {
            throw new IllegalArgumentException("자동차가 한 대 이상이어야 합니다.");
        }
        this.cars = cars;
        this.tryNumber = tryNumber;
    }

    public static Race of(List<String> carNames, Integer tryNumber) {
        List<Car> cars = new ArrayList<Car>();
        for (String carName : carNames) {
            cars.add(car(carName));
        }
        return new Race(cars, tryNumber);
    }

    public void proceed() {
        assert isNotFinished();
        tryNumber--;
        for (Car car : cars) {
            car.run();
        }
    }

    public boolean isNotFinished() {
        return tryNumber > 0;
    }

    public List<Car> snapshot() {
        return cars;
    }

}