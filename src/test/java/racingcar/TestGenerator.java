package racingcar;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class TestGenerator implements NumberGenerator {
    Queue<Integer> directions = new LinkedList<>();

    public void setForward() {
        this.directions.clear();
        this.directions.addAll(List.of(5, 5));
    }

    public void setStop() {
        this.directions.clear();
        this.directions.addAll(List.of(1, 1));
    }

    public void setForwardOnlyOne() {
        this.directions.clear();
        this.directions.addAll(List.of(5, 1));
    }

    @Override
    public int generate() {
        return this.directions.poll();
    }
}
