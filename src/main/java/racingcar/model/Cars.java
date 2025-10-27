package racingcar.model;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Cars {

    private List<Car> cars = new ArrayList<>();

    public Cars(List<Car> cars) {
        this.cars = cars;
    }

    public Cars(final String[] carNames) {
        for (final String carName : carNames) {
            cars.add(new Car(carName));
        }
    }

    public void move() {
        for (final Car car : cars) {
            car.move();
        }
    }

    public int getMaxScore() {
        int max = 0;
        for (Car car : cars) {
            if (car.getScore() > max) {
                max = car.getScore();
            }
        }
        return max;
    }

    public List<String> getCarNames() {
        return cars.stream()
                .map(Car::getName)
                .collect(Collectors.toList());
    }

    public List<Integer> getCarScores() {
        return cars.stream()
                .map(Car::getScore)
                .collect(Collectors.toList());
    }

    public List<String> getWinners() {
        int maxScore = getMaxScore();
        return cars.stream()
                .filter(car -> car.getScore() == maxScore)
                .map(Car::getName)
                .collect(Collectors.toList());
    }
}
