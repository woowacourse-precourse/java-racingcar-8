package racingcar.domain;

import java.util.*;
import java.util.stream.Collectors;

public final class Cars {
    private final List<Car> values;

    private Cars(List<Car> values) {
        this.values = List.copyOf(values);
    }

    public static Cars fromNames(List<String> names) {
        List<Car> cs = new ArrayList<>();
        for (String n : names) cs.add(Car.of(n));
        return new Cars(cs);
    }

    public Cars moveAll(BooleanSupplier shouldMove) {
        List<Car> next = new ArrayList<>(values.size());
        for (Car c : values) next.add(c.moveIf(shouldMove.getAsBoolean()));
        return new Cars(next);
    }

    public List<String> renderLines() {
        List<String> lines = new ArrayList<>(values.size());
        for (Car c : values) lines.add(c.render());
        return lines;
    }

    public String winnersCsv() {
        int max = values.stream().mapToInt(Car::distance).max().orElse(0);
        return values.stream()
                .filter(c -> c.distance() == max)
                .map(Car::name)
                .collect(Collectors.joining(", "));
    }

    @FunctionalInterface
    public interface BooleanSupplier {
        boolean getAsBoolean();
    }
}