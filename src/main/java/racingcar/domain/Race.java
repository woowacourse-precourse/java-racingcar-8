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

    private List<Car> runCars() {
        for (Car car : cars) {
            car.run();
        }
        return cars;
    }

    public List<CarRecordDto> play() {
        Map<String, List<Integer>> history = new LinkedHashMap<>();

        for (int i = 0; i < tryNumber; i++) {
            List<Car> result = runCars();
            for (Car car : result) {
                history
                        .computeIfAbsent(car.getName(), k -> new ArrayList<>())
                        .add(car.getPosition());
            }
        }

        return history.entrySet().stream()
                .map(e -> new CarRecordDto(e.getKey(), e.getValue()))
                .toList();
    }

}