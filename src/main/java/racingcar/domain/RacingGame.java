package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.output.RacingTracePrinter;

public class RacingGame {

    private final RacingTracePrinter racingTracePrinter;

    public RacingGame() {
        racingTracePrinter = new RacingTracePrinter();
    }

    public RacingWinners play(Cars cars, Integer tryCount) {

        racingTracePrinter.printHeader();

        while (tryCount > 0) {

            for (Car car : cars.getValue()) {

                int randomNumber = Randoms.pickNumberInRange(0, 9);
                checkNumberAndGo(car, randomNumber);
            }

            racingTracePrinter.print(cars);
            tryCount--;
        }

        return RacingWinners.from(cars);
    }

    private void checkNumberAndGo(Car car, int randomNumber) {

        if (randomNumber >= 4) {
            car.go();
        }
    }
}
