package racingcar.racingcar;

import racingcar.movingmethod.MovingMethod;

/**
 * 이름을 가짐
 * 이동을 함. (다만, 어떤 방식으로 이동하는지는 모름)
 */
public class RacingCar {

    private final String name;

    private final MovingMethod movingMethod;

    private int moveCnt;

    public RacingCar(String name, MovingMethod movingMethod) {
        this.name = name;
        this.movingMethod = movingMethod;
        this.moveCnt = 0;
    }

    public void move() {
        if (movingMethod.isMovable())
            this.moveCnt += 1;
    }

    public int getMoveCnt() {
        return moveCnt;
    }

    public String getName() {
        return name;
    }

}
