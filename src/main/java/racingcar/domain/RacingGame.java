package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;

public class RacingGame {

    public void play(Cars cars, Integer tryCount) {

        while (tryCount > 0) {

            for (Car car : cars.getValue()) {

                int randomNumber = Randoms.pickNumberInRange(0, 9);
                checkNumberAndGo(car, randomNumber);
            }

            tryCount--;
        }
    }

    private void checkNumberAndGo(Car car, int randomNumber) {

        if (randomNumber >= 4) {
            car.go();
        }
    }
}
