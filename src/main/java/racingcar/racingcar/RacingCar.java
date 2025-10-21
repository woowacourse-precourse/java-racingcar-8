package racingcar.racingcar;

import racingcar.movestrategy.MoveStrategy;

/**
 * 이름을 가짐
 * 이동을 함. (다만, 어떤 방식으로 이동하는지는 모름)
 */
public class RacingCar {

    private String name;

    private MoveStrategy moveStrategy;

    private int move_cnt;

    public RacingCar(String name, MoveStrategy moveStrategy) {
        this.name = name;
        this.moveStrategy = moveStrategy;
        this.move_cnt = 0;
    }

    public void move() {
        if (moveStrategy.isMovable())
            this.move_cnt += 1;
    }

}
