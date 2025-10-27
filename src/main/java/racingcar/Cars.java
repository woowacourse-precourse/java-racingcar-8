package racingcar;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Cars {
    private final List<Car> cars = new ArrayList<>();

    public Cars(List<String> names) {
        for (int i = 0; i < names.size(); i++) {
            cars.add(new Car(names.get(i)));
        }
    }

    public void moveAll() {
        for (int i = 0; i < cars.size(); i++) {
            cars.get(i).move();
        }
    }

    public List<Car> getCars() {
        return Collections.unmodifiableList(cars);
    }

    public List<String> findWinners() {
        List<String> winners = new ArrayList<>();
        int maxPosition = 0;

        for (int i = 0; i < cars.size(); i++) {
            int position = cars.get(i).getPosition();
            if (position > maxPosition) {
                maxPosition = position;
            }
        }

        for (int i = 0; i < cars.size(); i++) {
            if (cars.get(i).getPosition() == maxPosition) {
                winners.add(cars.get(i).getName());
            }
        }

        return winners;
    }
}
