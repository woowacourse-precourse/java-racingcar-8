package racingcar;

import camp.nextstep.edu.missionutils.Randoms;


public class RacingCar {
    final int MOVING_FORWARD_STANDARD = 4;
    int moveCount = 0;
    String carName;

    public RacingCar(String carName) {
        this.carName = carName;
    }

    void takeTurn() {
        int randomValue = Randoms.pickNumberInRange(0, 9);
        if (randomValue >= MOVING_FORWARD_STANDARD) {
            moveCount++;
        }
    }
}