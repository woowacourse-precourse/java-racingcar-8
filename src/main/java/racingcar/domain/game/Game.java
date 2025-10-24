package racingcar.domain.game;

import racingcar.domain.car.Car;
import racingcar.domain.car.CarSnapshot;
import racingcar.domain.common.NumberGenerator;

import java.util.ArrayList;
import java.util.List;

public class Game {
    private final List<Car> cars;
    private final MoveRule moveRule;
    private final List<List<CarSnapshot>> history;

    private Game(List<Car> cars, MoveRule moveRule, List<List<CarSnapshot>> history) {
        this.cars = cars;
        this.moveRule = moveRule;
        this.history = history;
    }

    public static Game of(List<Car> cars, MoveRule moveRule) {
        if (cars == null || cars.isEmpty()) {
            throw new IllegalArgumentException("자동차 목록이 비어 있습니다.");
        }
        return new Game(cars, moveRule, new ArrayList<>());
    }

    public void playRound(NumberGenerator numberGenerator) {
        for (Car car : cars) {
            car.tryMove(numberGenerator, moveRule);
        }
    }

    public void recordSnapShot() {
        List<CarSnapshot> carSnapshotList = cars.stream()
                .map(CarSnapshot::from)
                .toList();

        history.add(carSnapshotList);
    }

    public List<String> winnerNameList() {
        int max = cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);

        return cars.stream()
                .filter(car -> car.getPosition() == max)
                .map(Car::getName)
                .toList();
    }

    public List<List<CarSnapshot>> getHistory() {
        return List.copyOf(history);
    }
}