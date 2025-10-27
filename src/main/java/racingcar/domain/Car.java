package racingcar.domain;

import racingcar.strategy.MoveStrategy;

public class Car {
    private final String name;
    private int position = 0;

    public Car(String name) {
        // 이름 검증은 추후 연결
        this.name = name;
    }

    public void move(MoveStrategy strategy) {
        throw new UnsupportedOperationException("TBD");
    }

    public String name() {
        return name;
    }

    public int position() {
        return position;
    }
}
