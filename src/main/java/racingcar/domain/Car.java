package racingcar.domain;

import racingcar.domain.strategy.MoveStrategy;

import java.util.Objects;

public class Car {

    private final String name;   // 불변
    private int position;        // 게임 진행에 따라 변함

    public Car(String name) {
        validate(name);
        this.name = name;
        this.position = 0;
    }

    private void validate(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 비어 있을 수 없습니다.");
        }
        int len = name.length();
        if (len < 1 || len > 5) {
            throw new IllegalArgumentException("자동차 이름은 1자 이상 5자 이하여야 합니다. (입력: " + name + ")");
        }
    }

    public void move(MoveStrategy strategy, int number) {
        if (strategy.movable(number)) {
            this.position += 1;
        }
    }

    public String name() {
        return name;
    }

    public int position() {
        return position;
    }

    // 동등성은 '불변 식별자(name)'만 사용하여 해시 컬렉션 안전성 확보
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Car car)) return false;
        return Objects.equals(name, car.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}
