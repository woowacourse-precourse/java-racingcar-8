package racingcar.racingcar;

import racingcar.movestrategy.MovingStrategy;

/**
 * 이름을 가짐
 * 이동을 함. (다만, 어떤 방식으로 이동하는지는 모름)
 */
public class RacingCar {

    private final String name;

    private final MovingStrategy movingStrategy;

    private int moveCnt;

    public RacingCar(String name, MovingStrategy movingStrategy) {
        this.name = name;
        this.movingStrategy = movingStrategy;
        this.moveCnt = 0;
    }

    public void move() {
        if (movingStrategy.isMovable())
            this.moveCnt += 1;
    }

    public int getMoveCnt() {
        return moveCnt;
    }

    public String getName() {
        return name;
    }

}
