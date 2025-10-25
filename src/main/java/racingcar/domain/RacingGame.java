package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;

public class RacingGame {

    public static final int RANDOM_RANGE_START = 0;
    public static final int RANDOM_RANGE_END = 9;
    public static final int MOVE_FORWARD_CONDITION = 4;

    private final RacingCars racingCars;

    public RacingGame(RacingCars racingCars) {
        this.racingCars = racingCars;
    }

    public void decideRacingCarsMoveOrNot() {
        racingCars.getRacingCars().forEach(this::decideCarMoveOrNot);
    }

    private void decideCarMoveOrNot(Car car) {
        int randomValue = Randoms.pickNumberInRange(RANDOM_RANGE_START, RANDOM_RANGE_END);
        if (randomValue >= MOVE_FORWARD_CONDITION) {
            car.moveForward();
        }
    }

}
