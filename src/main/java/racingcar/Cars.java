package racingcar;

import java.util.Collections;
import java.util.List;
import java.util.ArrayList;

public class Cars {
    private final List<Car> cars;

    public Cars(String inputtedNames) {
        this.cars = new ArrayList<>();
        String[] names = inputtedNames.split(",");

        for (String name : names) {
            this.cars.add(new Car(name.trim()));
        }
    }

    public List<Car> getCars() {
        return Collections.unmodifiableList(cars);
    }

    public List<String> findWinners() {

        int maxPosition = findMaxPosition();

        return findWinnerNames(maxPosition);
    }

    private int findMaxPosition() {
        int maxPosition = 0;

        for (Car car : cars) {
            maxPosition = Math.max(maxPosition, car.getPosition());
        }

        return maxPosition;
    }

    private List<String> findWinnerNames(int maxPosition) {
        List<String> winnerNames = new ArrayList<>();

        for (Car car : cars) {
            if (car.getPosition() == maxPosition) {
                winnerNames.add(car.getName());
            }
        }

        return winnerNames;
    }
}
