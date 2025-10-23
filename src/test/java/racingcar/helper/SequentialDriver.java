package racingcar.helper;

import java.util.Queue;
import racingcar.hexagon.domain.Driver;
import racingcar.hexagon.domain.Vehicle;

public class SequentialDriver implements Driver {
    private final Queue<MovableState> states;

    public SequentialDriver(Queue<MovableState> states) {
        this.states = states;
    }

    @Override
    public void drive(Vehicle vehicle) {
        MovableState state = states.poll();

        if (state == MovableState.FORWARD) {
            vehicle.move();
            return;
        }

        vehicle.stop();
    }

}
