package racingcar;

import java.util.List;

public class Racing {
    private List<Car> cars;
    private int moveTimes;

    private Racing(List<Car> cars, int moveTimes) {
        this.cars = cars;
        this.moveTimes = moveTimes;
    }

    private static void validateRacingCars(List<Car> cars) {
        if (cars.stream().map(Car::getName).distinct().count() != cars.size()) {
            throw new IllegalArgumentException("하나의 레이싱에 같은 이름의 자동차가 2개 이상 있으면 안됩니다.");
        }
    }

    private static void validateMoveTimes(int moveTimes) {
        if (moveTimes < 0) {
            throw new IllegalArgumentException("레이싱 이동 횟수는 음이 아닌 정수여야합니다.");
        }
    }

    public static Racing create(List<Car> cars, int moveTimes) {
        validateRacingCars(cars);
        validateMoveTimes(moveTimes);
        return new Racing(cars, moveTimes);
    }

    public List<Car> getCars() {
        return cars;
    }

    public int getMoveTimes() {
        return moveTimes;
    }
}
