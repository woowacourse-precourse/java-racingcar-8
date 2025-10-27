package racingcar.domain;

import java.util.List;

public final class Cars {
    private final List<Car> list;
    public Cars(List<Car> list) { this.list = List.copyOf(list); }
    public List<Car> asList() { return list; }
    public List<String> winners() {
        int max = list.stream().mapToInt(Car::position).max().orElse(0);
        return list.stream().filter(c -> c.position() == max).map(Car::name).toList();
    }
}
