package racingcar.domain.engine;

import racingcar.domain.car.Engine;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class TestEngine implements Engine {

    private final Queue<TestMoving> moveQueue;

    public TestEngine(TestMoving... signals) {
        this.moveQueue = new LinkedList<>(List.of(signals));
    }

    @Override
    public void refuel() {
        // do nothing
    }

    @Override
    public boolean canRun() {
        if(this.moveQueue.isEmpty()) {
            return false;
        }
        TestMoving testMoving = this.moveQueue.poll();
        return testMoving.canMove();
    }

}
