package racingcar.domain;

import racingcar.port.NumberGenerator;

import java.util.ArrayList;
import java.util.List;

public final class Race {
    private final Cars cars;
    public Race(Cars cars) { this.cars = cars; }

    public List<List<CarSnapshot>> run(int rounds, NumberGenerator gen) {
        List<List<CarSnapshot>> snaps = new ArrayList<>();
        for (int r = 0; r < rounds; r++) {
            moveOneRound(gen);
            snaps.add(snapshot()); // ← 각 라운드의 값 스냅샷
        }
        return snaps;
    }

    private void moveOneRound(NumberGenerator gen) {
        for (Car c : cars.asList()) {
            if (gen.pick0to9() >= 4) c.advance();
        }
    }

    private List<CarSnapshot> snapshot() {
        List<CarSnapshot> list = new ArrayList<>();
        for (Car c : cars.asList()) {
            list.add(new CarSnapshot(c.name(), c.position()));
        }
        return List.copyOf(list); // 불변 리스트
    }
}