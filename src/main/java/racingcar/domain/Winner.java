package racingcar.domain;

import java.util.List;
import java.util.stream.Collectors;

public class Winner {
    private final List<String> winnerNames;

    public Winner(List<Car> cars) {
        if (cars == null || cars.isEmpty()) {
            throw new IllegalArgumentException("자동차 목록이 비어있습니다.");
        }
        this.winnerNames = findWinners(cars);
    }

    private List<String> findWinners(List<Car> cars) {
        int maxPosition = findMaxPosition(cars);
        return cars.stream()
                .filter(car -> car.getPosition().getValue() == maxPosition)
                .map(Car::getName)
                .collect(Collectors.toList());
    }

    private int findMaxPosition(List<Car> cars) {
        return cars.stream()
                .mapToInt(car -> car.getPosition().getValue())
                .max()
                .orElse(0);
    }

    public List<String> getWinnerNames() {
        return List.copyOf(winnerNames);
    }

    public String getDisplayString() {
        return String.join(", ", winnerNames);
    }

    public boolean isSingleWinner() {
        return winnerNames.size() == 1;
    }

    @Override
    public String toString() {
        return "Winner{" + "winnerNames=" + winnerNames + '}';
    }
}
