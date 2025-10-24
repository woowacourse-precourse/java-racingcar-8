package racingcar.simulator;

import racingcar.domain.Car;
import racingcar.domain.MoveStrategy;
import racingcar.domain.RacingCars;
import racingcar.domain.RandomMoveStrategy;

public class Racing {
    private final MoveStrategy strategy;

    public Racing() {
        this.strategy = new RandomMoveStrategy();
    }

    public void race(RacingCars cars, int count) {
        for (int round = 1; round <= count; round++) {
            cars.moveAll(strategy);
            printRoundResult(cars, round);
        }
    }

    private static void printRoundResult(RacingCars racingCars, int round) {
        for (Car car : racingCars.getCars()) {
            System.out.println(car.getName() + " : " + repeatDash(car.getPosition()));
        }
        System.out.println();
    }

    private static String repeatDash(int position) {
        return "-".repeat(position);
    }
}
