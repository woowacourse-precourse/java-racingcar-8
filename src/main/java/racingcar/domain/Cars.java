package racingcar.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Cars {

    private static final int MIN_CAR_COUNT = 2;

    private final List<Car> cars;

    public Cars(List<String> names) {
        validateCarNames(names);
        this.cars = createCarsListFromCarNameList(names);
    }

    private void validateCarNames(List<String> names) {
        if (names == null || names.size() < MIN_CAR_COUNT) {
            throw new IllegalArgumentException("경주에는 최소 2대의 자동차가 필요합니다.");
        }
    }

    private List<Car> createCarsListFromCarNameList(List<String> names) {
        List<Car> carList = new ArrayList<>();
        for (String name : names) {
            carList.add(new Car(name));
        }
        return carList;
    }

    public void moveForwardCar(int index) {
        cars.get(index).move();
    }

    public List<Car> getCars() {
        return Collections.unmodifiableList(cars);
    }

    public List<Car> findWinners() {
        int maxPosition = findMaxPosition();
        return findCarsWithPosition(maxPosition);
    }

    private int findMaxPosition() {
        int max = 0;
        for (Car car : cars) {
            if (car.getPosition() > max) {
                max = car.getPosition();
            }
        }
        return max;
    }

    private List<Car> findCarsWithPosition(int position) {
        List<Car> winners = new ArrayList<>();
        for (Car car : cars) {
            if (car.getPosition() == position) {
                winners.add(car);
            }
        }
        return winners;
    }
}
