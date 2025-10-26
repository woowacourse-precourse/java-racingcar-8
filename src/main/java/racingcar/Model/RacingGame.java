package racingcar.Model;

import java.util.ArrayList;
import java.util.List;
import racingcar.View.OutputView;

public class RacingGame {
    private final List<Car> cars;
    private final MoveStrategy moveStrategy;

    public RacingGame(List<Car> cars, MoveStrategy moveStrategy) {
        this.cars = new ArrayList<>(cars);
        this.moveStrategy = moveStrategy;
    }

    public void playRound() {
        for (Car car : cars) {
            car.move(moveStrategy.canMove());
        }
    }

    public void playAllRounds(int tryCount) {
        System.out.println("\n실행 결과");
        for (int i = 0; i < tryCount; i++) {
            playRound();
            OutputView.printRoundResult(cars);
        }
    }

    public List<Car> getCars() {
        return cars;
    }

    public List<Car> findWinners() {
        int maxPosition = cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);

        return cars.stream()
                .filter(car -> car.getPosition() == maxPosition)
                .toList();
    }

}
