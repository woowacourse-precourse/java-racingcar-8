package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {
    private final String name; // 자동차 이름
    private int position = 0;  // 현재 위치 (초기값 0)

    public Car(String name) {
        validateName(name);
        this.name = name;
    }

    private void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("자동차 이름은 비어 있을 수 없습니다.");
        }
        if (name.length() < 1 || name.length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 1~5자 이내여야 합니다.");
        }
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