package racingcar.domain;
// 자동차 한 대의 상태와 행동을 관리하는 도메인 객체

import racingcar.strategy.MoveStrategy;

public class Car {
    // 이름을 받아 자동차를 생성 (초기 위치는 0)
    private final String name;
    private int position;

    public Car(String name) {
        this.name = name;
    // 전략에 따라 자동차를 이동시킴
        this.position = 0;
    }

    public void move(MoveStrategy strategy) {
        int randomValue = strategy.generateRandomNumber();
        if (strategy.shouldMove(randomValue)) {
            position++;
    // 자동차 이름 반환
        }
    }

    public String getName() {
    // 현재 위치 반환
        return name;
    }

    public int getPosition() {
    // 위치를 하이픈으로 시각화하여 반환
        return position;
    }

    public String getPositionDisplay() {
        String result = "";
        for (int i = 0; i < position; i++) {
            result += "-";
        }
        return result;
    }
}

