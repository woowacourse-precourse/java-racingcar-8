package racingcar.domain;

import java.util.List;

public class Cars {
    private final List<Car> cars;

    public Cars(List<Car> cars) {
        this.cars = cars;
    }

    public void moveAll() {
        for (Car car : cars) {
            car.move();
        }
    }

    public List<CarStatus> getGameStatus() {
        return cars.stream()
                .map(car -> new CarStatus(car.getName(), car.getPosition()))
                .toList();
    }

    public List<Car> getGameWinner() {
        int maxPosition = findMaxPosition();
        return filterWinnersByPosition(maxPosition);
    }

    public List<String> getWinnerNames() {
        return getGameWinner().stream()
                .map(Car::getName)
                .toList();
    }

    private int findMaxPosition() {
        return cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);
    }

    private List<Car> filterWinnersByPosition(int maxPosition) {
        return cars.stream()
                .filter(car -> car.getPosition() == maxPosition)
                .toList();
    }
}
