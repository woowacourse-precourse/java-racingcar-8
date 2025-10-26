package racingcar.domain;

import java.util.List;

public class Winners {

    private static final String WINNER_NAME_DELIMITER = ", ";

    private final List<Car> winners;

    public Winners(List<Car> winners) {
        validate(winners);
        this.winners = winners;
    }

    private void validate(List<Car> winners) {
        if(winners == null || winners.isEmpty()) {
            throw new IllegalArgumentException();
        }
    }

    @Override
    public String toString() {
        List<String> names = winners.stream()
                .map(Car::getName)
                .toList();
        return String.join(WINNER_NAME_DELIMITER, names);
    }
}
