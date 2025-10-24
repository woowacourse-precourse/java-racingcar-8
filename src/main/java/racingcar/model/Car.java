package racingcar.model;

import static camp.nextstep.edu.missionutils.Randoms.pickNumberInList;

import java.util.List;

/**
 * Car 클래스는 자동차 경주 게임에서 각 자동차의 상태와 동작을 관리합니다.
 * 이 클래스는 자동차의 이름, 현재 위치, 이동 로직을 포함합니다.
 */
public class Car {
    private static final int MOVE_THRESHOLD = 4;
    private static final List<Integer> RANDOM_NUMBER_POOL = List.of(0, 1, 2, 3, 4, 5, 6, 7, 8, 9);

    private final String name;
    private int position;

    public Car(String name) {
        this.name = name;
        this.position = 0;
    }

    public void tryMove() {
        if (pickNumberInList(RANDOM_NUMBER_POOL) >= MOVE_THRESHOLD){
            position++;
        }
    }

    public String getPositionDisplay() {
        StringBuilder sb = new StringBuilder();
        sb.append(name+" : ");

        String move = "-";
        sb.append(move.repeat(position));

        return sb.toString();
    }
}
