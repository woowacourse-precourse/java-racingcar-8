package racingcar.domain;

import racingcar.strategy.MoveStrategy;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public final class RacingGame {
    private final List<Car> cars;

    public RacingGame(List<Car> cars) {
        this.cars = new ArrayList<>(cars);
    }


    public void playOneRound(List<MoveStrategy> strategies) {
        for (int i = 0; i < cars.size(); i++) {
            cars.get(i).move(strategies.get(i));
        }
    }

    public void playOneRound(MoveStrategy strategy) {
        for (Car car : cars) {
            car.move(strategy);
        }
    }

    public Winners findWinners() {
        int max = cars.stream().mapToInt(Car::position).max().orElse(0);
        List<String> winnerNames = cars.stream()
                .filter(c -> c.position() == max)
                .map(Car::name)
                .collect(Collectors.toList());
        return new Winners(winnerNames);
    }

    public List<Car> cars() {
        return List.copyOf(cars);
    }
}
