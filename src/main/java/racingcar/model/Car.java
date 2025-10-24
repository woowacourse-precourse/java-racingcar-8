package racingcar.model;

import static camp.nextstep.edu.missionutils.Randoms.pickNumberInRange;

/**
 * Car 클래스는 자동차 경주 게임에서 각 자동차의 상태와 동작을 관리합니다.
 * 이 클래스는 자동차의 이름, 현재 위치, 이동 로직을 포함합니다.
 */
public class Car {
    private static final int MOVE_THRESHOLD = 4;
    private static final int MIN_RANDOM_NUMBER = 0;
    private static final int MAX_RANDOM_NUMBER = 9;

    private final String name;
    private int position;

    public Car(String name) {
        this.name = name;
        this.position = 0;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    public void tryMove() {
        if (pickNumberInRange(MIN_RANDOM_NUMBER,MAX_RANDOM_NUMBER) >= MOVE_THRESHOLD){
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
