package racingcar.domain;

import java.util.List;
import racingcar.util.MoveCondition;

public class RoundPlayer {

    private final MoveCondition moveCondition;

    public RoundPlayer(MoveCondition moveCondition) {
        this.moveCondition = moveCondition;
    }

    public void play(List<Car> cars) {
        for (Car car : cars) {
            if (moveCondition.canMove()) {
                car.move();
            }
        }
    }
}
