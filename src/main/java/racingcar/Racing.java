package racingcar;

import java.util.List;

public class Racing {
    private List<Car> cars;
    private int moveTimes;
    
    private static void validateRacingCars(List<Car> cars) {
        if (cars.stream().map(Car::getName).distinct().count() != cars.size()) {
            throw new IllegalArgumentException("하나의 레이싱에 같은 이름의 자동차가 2개 이상 있으면 안됩니다.");
        }
    }
}
