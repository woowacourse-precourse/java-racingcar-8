package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;

public class RacingGame {
    private static final int THRESHOLD = 4;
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

    public void moveOnce() {
        for (Car car : cars) {
            int r = Randoms.pickNumberInRange(0, 9);
            if (r >= THRESHOLD) {
                car.move();
            }
        }
    }

    public List<Car> getCars() {
        return cars;
    }
}