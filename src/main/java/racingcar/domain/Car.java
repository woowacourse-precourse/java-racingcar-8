package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {
    private final String name; // 자동차 이름
    private int position = 0;  // 현재 위치 (초기값 0)

    public Car(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    public void move(MoveStrategy strategy) {
        if (strategy == null) {
            throw new IllegalArgumentException("이동 전략이 필요합니다.");
        }
        if (strategy.canMove()) {
            position++;
        }
    }
}