package racingcar.racingcar;

import racingcar.movestrategy.MoveStrategy;

/**
 * 이름을 가짐
 * 이동을 함. (다만, 어떤 방식으로 이동하는지는 모름)
 */
public class RacingCar {

    private final String name;

    private final MoveStrategy moveStrategy;

    private int moveCnt;

    public RacingCar(String name, MoveStrategy moveStrategy) {
        this.name = name;
        this.moveStrategy = moveStrategy;
        this.moveCnt = 0;
    }

    public void move() {
        if (moveStrategy.isMovable())
            this.moveCnt += 1;
    }

    public int getMoveCnt() {
        return moveCnt;
    }

    public String getName() {
        return name;
    }

    public void printMoveCnt(){
        System.out.print(name + ": ");
        for(int i = 0; i< moveCnt; i++){
            System.out.print('-');
        }
        System.out.println();
    }

}
