package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {

    // 랜덤 숫자가 4 이상일 때 전진
    private static final int FORWARD_CONDITION = 4;

    private final String name;
    private int position = 0;

    public Car(String name) {
        this.name = name;
    }

    // 0-9 사이의 무작위 값을 생성, 4 이상일 경우 position을 1 증가
    public void move() {
        int randomNumber = Randoms.pickNumberInRange(0, 9);
        if (randomNumber >= FORWARD_CONDITION) {
            this.position++;
        }
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }
}