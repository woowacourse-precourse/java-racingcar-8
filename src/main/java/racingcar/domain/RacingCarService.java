package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.utils.CarFactory;

public class RacingCarService {

    public void startRace(String[] carNames, int tryCount) {

        Car[] cars = CarFactory.makeCars(carNames);

        for (int i = 0; i < tryCount; i++) {
            runSingleRound(cars);
        }
    }

    private void runSingleRound(Car[] cars) {
        for (Car car : cars) {
            if (shouldCarMoveForward()){
                car.moveForward();
            }
        }
    }

    private boolean shouldCarMoveForward() {
        return Randoms.pickNumberInRange(0, 9) >= 4;
    }
}
