package racingcar.repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import racingcar.domain.Car;

public class RaceHistory {

    private final List<List<Car>> history = new ArrayList<>();

    public void recordRound(List<Car> cars) {
        history.add(creatCopyCars(cars));
    }

    public List<Car> getWinner() {
        if (history.isEmpty()) {
            return Collections.emptyList();
        }

        List<Car> cars = history.getLast();

        int maxPosition = getMaxPosition(cars);

        return getWinners(cars, maxPosition);
    }

    public List<List<Car>> getHistory() {
        return Collections.unmodifiableList(history);
    }

    private List<Car> creatCopyCars(List<Car> cars) {
        return cars.stream()
                .map(Car::copy)
                .toList();
    }

    private int getMaxPosition(List<Car> cars) {
        return cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);
    }

    private List<Car> getWinners(List<Car> cars, int maxPosition) {
        return cars.stream()
                .filter(car -> car.getPosition() == maxPosition)
                .toList();
    }

}
