package racingcar.service;

import java.util.ArrayList;
import java.util.List;
import racingcar.model.Car;

public class GameService {
    private final List<Car> cars;

    public GameService() {
        cars = new ArrayList<>();
    }

    public void makeCars(String input) {
        String[] carNames = input.split(",");
        for (String name : carNames) {
            cars.add(new Car(name));
        }
    }
}
