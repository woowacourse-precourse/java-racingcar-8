package racingcar.domain;

import java.util.Collections;
import java.util.List;

public final class RoundSnapshot {

    private final List<CarSnapshot> cars;

    public RoundSnapshot(List<CarSnapshot> cars) {
        this.cars = List.copyOf(cars); // 방어적 복사 + 불변화
    }

    public List<CarSnapshot> getCars() {
        return Collections.unmodifiableList(cars);
    }
}
