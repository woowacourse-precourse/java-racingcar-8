package racingcar.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import racingcar.util.RacingCarPrinter;

public class RacingCarGame {
    private List<Car> cars;
    private int attemptCount;
    private static final Random random = new Random();

    public RacingCarGame(List<String> carNames, int attemptCount) {
        prepareCars(carNames);
        this.attemptCount = attemptCount;
    }

    public void play() {
        System.out.println("실행 결과");
        for (int i = 0; i < attemptCount; i++) {
            for (int j = 0; j < cars.size(); j++) {
                int number = random.nextInt(10);
                if (number >= 4) {
                    cars.get(j).move();
                }
            }
            RacingCarPrinter.printExecutionResult(this.cars);
        }
    }

    private void prepareCars(List<String> carNames) {
        cars = new ArrayList<>();
        for (String name : carNames) {
            cars.add(new Car(name));
        }
    }
}
