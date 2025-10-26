package racingcar.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Cars {
    private final List<Car> cars;

    public Cars(List<String> names) {
        this.cars = createCars(names);
    }

    private List<Car> createCars(List<String> names) {
        List<Car> createdCars = new ArrayList<>();
        for (String name : names) {
            createdCars.add(new Car(name));
        }
        return createdCars;
    }

    public void moveAll() {
        for (Car car : cars) {
            car.move();
        }
    }

    public int getMaxPosition() {
        int maxPosition = 0;
        for (Car car : cars) {
            if (car.getPosition() > maxPosition) {
                maxPosition = car.getPosition();
            }
        }
        return maxPosition;
    }

    public List<String> getWinnerNames() {
        int maxPosition = getMaxPosition();
        return findCarNamesAtPosition(maxPosition);
    }

    private List<String> findCarNamesAtPosition(int position) {
        List<String> winners = new ArrayList<>();
        for (Car car : cars) {
            if (car.getPosition() == position) {
                winners.add(car.getName());
            }
        }
        return winners;
    }

    public List<Car> getCars() {
        return Collections.unmodifiableList(cars); // 불변 리스트 반환
    }
}
