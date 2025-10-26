package racingcar.model;

import java.util.List;
import racingcar.common.policy.MovePolicy;
import racingcar.snapshot.CarStatus;

public class Participants {
    private final List<Car> cars;

    public Participants(List<Car> cars) {
        this.cars = cars;
    }

    public void moveAll(MovePolicy movePolicy) {
    }

    public List<CarStatus> getRaceStatus() {
        return null;
    }

    public List<String> getWinner() {
        return null;
    }
}
