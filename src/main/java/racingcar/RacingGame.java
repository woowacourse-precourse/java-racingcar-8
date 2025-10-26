package racingcar;

import java.util.ArrayList;
import java.util.List;

public class RacingGame {
    private final List<Car> cars;

    public RacingGame(List<String> names) {
        if (names == null || names.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 1개 이상이어야 합니다.");
        }
        this.cars = toCars(names);
    }

    private List<Car> toCars(List<String> names) {
        List<Car> list = new ArrayList<>();
        for (String n : names) {
            list.add(new Car(n));
        }
        return list;
    }

    public List<Car> getCars() {
        return cars;
    }
}