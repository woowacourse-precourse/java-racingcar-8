package racingcar;

import java.util.Arrays;
import java.util.List;

public class Cars {
    private final List<Car> cars;

    public Cars(Car... carArray) {
        this.cars = Arrays.asList(carArray);
    }

    public int size() {
        return cars.size();
    }

    public void moveAll(MoveCondition moveCondition) {
        for (Car car : cars) {
            car.move(moveCondition);
        }
    }

    public List<Integer> getPositions() {
        return cars.stream()
                .map(Car::getPosition)
                .toList();
    }
}
