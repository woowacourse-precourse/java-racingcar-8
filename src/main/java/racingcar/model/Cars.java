package racingcar.model;

import java.util.List;

public class Cars {

    private static final String INVALID_SIZE = "자동차가 한 대 이상 필요합니다";
    private static final String INVALID_NOT_NULL = "자동차는 null일 수 없습니다.";

    private final List<Car> cars;

    private Cars(List<Car> cars) {
        validateSize(cars);
        validateNull(cars);
        this.cars = List.copyOf(cars);
    }

    public static Cars of(List<Car> cars) {
        return new Cars(cars);
    }

    public void moveAll(RandomNumber randomNumber) {
        for (Car car : cars) {
            car.move(randomNumber);
        }
    }

    public List<String> findWinner() {
        int max = getMaxPosition();

        return cars.stream()
                .filter(car -> car.getPosition() == max)
                .map(Car::getName)
                .toList();
    }

    public List<Car> asList() {
        return List.copyOf(cars);
    }

    private int getMaxPosition() {
        return cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);
    }

    private static void validateSize(List<Car> cars) {
        if (cars == null || cars.isEmpty()) {
            throw new IllegalArgumentException(INVALID_SIZE);
        }
    }

    private static void validateNull(List<Car> cars) {
        for (Car car : cars) {
            if (car == null) {
                throw new IllegalArgumentException(INVALID_NOT_NULL);
            }
        }
    }

}
