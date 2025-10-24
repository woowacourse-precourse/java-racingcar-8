package racingcar.model;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Winner {
    private final List<Car> cars;

    public Winner(List<Car> cars) {
        this.cars = cars;
    }

    public String decide() {
        Optional<Car> winnerOptional = cars.stream()
                .max(Comparator.comparing(car -> car.getDistance().length()));
        return winnerOptional.get().getName();
    }
}
