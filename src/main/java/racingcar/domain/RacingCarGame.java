package racingcar.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import racingcar.view.RaceTrackPrinter;

public class RacingCarGame {
    private List<Car> cars;
    private int attemptCount;
    private static final Random random = new Random();

    private static final int RANDOM_BOUND = 10; // 0~9 난수 생성
    private static final int MOVE_THRESHOLD = 4; // 4 이상이면 이동

    public RacingCarGame(List<String> carNames, int attemptCount) {
        prepareCars(carNames);
        this.attemptCount = attemptCount;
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
            int number = random.nextInt(RANDOM_BOUND);
            if (number >= MOVE_THRESHOLD) {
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
