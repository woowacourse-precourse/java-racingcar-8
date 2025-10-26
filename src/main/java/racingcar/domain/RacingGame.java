package racingcar.domain;

import racingcar.strategy.MoveStrategy;
import racingcar.view.OutputView;
import java.util.ArrayList;
import java.util.List;

public class RacingGame {
    private final List<Car> cars;
    private final int racingCount;
    private final MoveStrategy moveStrategy;

    public RacingGame(List<String> carNames, int racingCount, MoveStrategy moveStrategy) {
        this.cars = CarFactory.createCars(carNames);
        this.racingCount = racingCount;
        this.moveStrategy = moveStrategy;
    }

    public void start() {
        OutputView.printExecutionResult();
        for (int i = 0; i < racingCount; i++) {
            playOneRound();
            OutputView.printRoundResult(cars);
        }
        announceWinners();
    }

    private void playOneRound() {
        for (int i = 0; i < cars.size(); i++) {
            Car car = cars.get(i);
            car.move(moveStrategy);
        }
    }

    private void announceWinners() {
        List<String> winners = findWinners();
        OutputView.printWinners(winners);
    }

    private List<String> findWinners() {
        int maxPosition = findMaxPosition();
        List<String> winners = new ArrayList<>();

        for (int i = 0; i < cars.size(); i++) {
            Car car = cars.get(i);
            if (car.getPosition() == maxPosition) {
                winners.add(car.getName());
            }
        }

        return winners;
    }

    private int findMaxPosition() {
        int max = 0;
        for (int i = 0; i < cars.size(); i++) {
            Car car = cars.get(i);
            if (car.getPosition() > max) {
                max = car.getPosition();
            }
        }
        return max;
    }

    public List<Car> getCars() {
        return cars;
    }
}

