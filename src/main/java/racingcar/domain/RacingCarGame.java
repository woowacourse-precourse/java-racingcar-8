package racingcar.domain;

import java.util.ArrayList;
import java.util.List;
import racingcar.util.DefaultRandomNumberGenerator;
import racingcar.util.MoveCondition;
import racingcar.util.RandomMoveCondition;
import racingcar.view.RaceTrackPrinter;

public class RacingCarGame {
    private List<Car> cars;
    private int attemptCount;
    private final MoveCondition moveCondition;

    public RacingCarGame(List<String> carNames, int attemptCount) {
        prepareCars(carNames);
        this.attemptCount = attemptCount;
        this.moveCondition = new RandomMoveCondition(new DefaultRandomNumberGenerator());
    }

    public void play() {
        System.out.println("실행 결과");
        for (int i = 0; i < attemptCount; i++) {
            moveCars();
            RaceTrackPrinter.printExecutionResult(cars);
        }
    }

    private void moveCars() {
        for (Car car : cars) {
            if (moveCondition.canMove()) {
                car.move();
            }
        }
    }

    public List<String> getWinners() {
        List<String> winners = new ArrayList<>();
        int maxPostiion = 0;

        for (Car car : cars) {
            if (car.getPosition() > maxPostiion) {
                maxPostiion = car.getPosition();
            }
        }

        for (Car car : cars) {
            if (car.getPosition() == maxPostiion) {
                winners.add(car.getName());
            }
        }
        return winners;
    }

    private void prepareCars(List<String> carNames) {
        cars = new ArrayList<>();
        for (String name : carNames) {
            cars.add(new Car(name));
        }
    }
}
