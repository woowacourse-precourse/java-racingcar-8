package racingcar;

import java.lang.management.ManagementFactory;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class TestGenerator implements NumberGenerator {
    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    Queue<Integer> directions = new LinkedList<>();

    public void setForward() {
        this.directions.clear();
        this.directions.addAll(List.of(MOVING_FORWARD, MOVING_FORWARD));
    }

    public void setStop() {
        this.directions.clear();
        this.directions.addAll(List.of(STOP, STOP));
    }

    public void setForwardOnlyOne() {
        this.directions.clear();
        this.directions.addAll(List.of(MOVING_FORWARD, STOP));
    }

    @Override
    public int generate() {
        return this.directions.poll();
    }
}
