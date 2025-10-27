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
            for (Car c : cars.asList()) if (gen.pick0to9() >= 4) c.advance();
            snaps.add(List.copyOf(cars.asList()));
        }
        return snaps;
    }
}
