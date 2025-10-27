package racingcar;

import java.util.Objects;

// 이름과 회차를 unique (키값) 필드로 가짐
public class CarKey {

    private final String name;
    private final Integer round;

    CarKey (String name, Integer round) {
        this.name = name;
        this.round = round;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CarKey that)) {
            return false;
        }
        // 이름과 회차 기준 중복 방지
        return Objects.equals(round, that.round) && Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, round);
    }
}
