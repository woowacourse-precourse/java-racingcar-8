package racingcar.model;

import java.util.ArrayList;
import java.util.List;

public class Cars {
    private final List<Car> cars = new ArrayList<>();

    public Cars(List<String> names) {
        for (String n : names) {
            cars.add(new Car(n));
        }
    }

    public List<Car> getAll() {
        return new ArrayList<>(cars);
    }

    public int findMaxPosition() {
        int max = 0;
        for (Car c : cars) {
            if (c.getPosition() > max) {
                max = c.getPosition();
            }
        }
        return max;
    }

    public List<String> findWinnerNames() {
        int max = findMaxPosition();
        List<String> winners = new ArrayList<>();
        for (Car c : cars) {
            if (c.getPosition() == max) {
                winners.add(c.getName());
            }
        }
        return winners;
    }
}
