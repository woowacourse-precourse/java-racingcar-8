package racingcar.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Cars {

    private final List<Car> values = new ArrayList<>();

    public Cars(String[] names) {
        for (String name : names) {
            values.add(new Car(name));
        }
        if (values.isEmpty()) {
            throw new IllegalArgumentException("자동차가 하나 이상이어야 합니다.");
        }
    }

    public void advanceAll(MovePolicy policy) {
        for (Car car : values) {
            car.move(policy.canMove());
        }
    }

    public List<Car> getValues() {
        return Collections.unmodifiableList(values);
    }

    public int maxPosition() {
        int max = 0;
        for (Car car : values) {
            if (car.getPosition() > max) {
                max = car.getPosition();
            }
        }
        return max;
    }

    public List<String> winnerNames() {
        int max = maxPosition();
        List<String> winners = new ArrayList<>();
        for (Car car : values) {
            if (car.getPosition() == max) {
                winners.add(car.getName());
            }
        }
        return winners;
    }
}
