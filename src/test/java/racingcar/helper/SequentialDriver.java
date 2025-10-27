package racingcar.helper;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.Queue;
import racingcar.hexagon.domain.Driver;
import racingcar.hexagon.domain.Vehicle;

public class SequentialDriver implements Driver {
    private final Queue<MovableState> states;

    public SequentialDriver(MovableState... states) {
        Queue<MovableState> queue = new ArrayDeque<>();
        Collections.addAll(queue, states);
        this.states = queue;
    }

    @Override
    public <V extends Vehicle<V>> V drive(V vehicle) {
        MovableState state = states.poll();

        if (state == MovableState.MOVE) {
            return vehicle.move();
        }

        return vehicle.stop();
    }

}
