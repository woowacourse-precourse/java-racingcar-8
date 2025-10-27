package racingcar.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static camp.nextstep.edu.missionutils.Randoms.pickNumberInRange;

public class Race {
    private final List<Car> cars;

    public Race(List<Car> cars) {
        this.cars = new ArrayList<>(cars);  // 자동차 리스트 변경 방어
    }

    public List<Car> getCars() {
        return Collections.unmodifiableList(cars);
    }

    public void playOneRound(MoveRule rule) {
        for (Car c : cars) {
            int n = pickNumberInRange(0, 9);
            c.forward(rule.canMove(n));
        }
    }

    public int maxDistance() {
        int max = 0;
        for (Car c : cars) {
            if (c.getDistance() > max)
                max = c.getDistance();
        }
        return max;
    }

}
