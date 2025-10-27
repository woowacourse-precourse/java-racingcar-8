package racingcar.domain;

import racingcar.port.NumberGenerator;

import java.util.ArrayList;
import java.util.List;

public final class Race {
    private final Cars cars;
    public Race(Cars cars) { this.cars = cars; }

    public List<List<Car>> run(int rounds, NumberGenerator gen) {
        List<List<Car>> snaps = new ArrayList<>();
        for (int r = 0; r < rounds; r++) {
            moveOneRound(gen);
            snaps.add(snapshot());
        }
        return snaps;
    }

    private void moveOneRound(NumberGenerator gen) {
        for (Car c : cars.asList()) {
            if (shouldAdvance(gen)) {
                c.advance();
            }
        }
    }

    private boolean shouldAdvance(NumberGenerator gen) {
        return gen.pick0to9() >= 4;
    }

    private List<Car> snapshot() {
        return List.copyOf(cars.asList());
    }
}