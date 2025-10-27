package racingcar.domain;

import java.util.List;

public class Grid {
    private final List<Car> entries;

    public Grid(List<Car> entries) {
        validate(entries);
        this.entries = List.copyOf(entries);
    }

    private void validate(List<Car> entries) {
        if (entries == null || entries.isEmpty()) {
            throw new IllegalArgumentException("자동차는 한 대 이상이어야 합니다.");
        }

        long distinct = entries.stream()
                .map(Car::name)
                .distinct()
                .count();
        if (distinct != entries.size()) {
            throw new IllegalArgumentException("자동차 이름은 중복될 수 없습니다.");
        }
    }

    public void moveAll(NumberSource source) {
        entries.forEach(car -> car.tryMove(source.generate()));
    }

    public List<Car> entries() {
        return entries;
    }

    public List<Car> winners() {
        int max = entries.stream().mapToInt(Car::positionValue).max().orElse(0);
        return entries.stream()
                .filter(c -> c.positionValue() == max)
                .toList();
    }
}