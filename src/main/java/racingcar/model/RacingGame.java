package racingcar.model;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.List;

import static racingcar.global.exception.ErrorCode.INVALID_RANDOM_RANGE;

public class RacingGame {

    private static final int RANDOM_RANGE_START = 0;
    private static final int RANDOM_RANGE_END = 9;
    private static final int MOVE_FORWARD_CONDITION = 4;
    private static final String NEW_LINE = "\n";

    private final RacingCars racingCars;
    private final int tryCount;

    public RacingGame(RacingCars racingCars, int tryCount) {
        this.racingCars = racingCars;
        this.tryCount = tryCount;
    }

    public void decideRacingCarsMoveOrNot() {
        racingCars.getRacingCars().forEach(this::decideCarMoveOrNot);
    }

    private void decideCarMoveOrNot(Car car) {
        int randomValue = Randoms.pickNumberInRange(RANDOM_RANGE_START, RANDOM_RANGE_END);
        validateRandomValueRange(randomValue);
        if (randomValue >= MOVE_FORWARD_CONDITION) {
            car.moveForward();
        }
    }

    private void validateRandomValueRange(int randomValue) {
        if (randomValue < RANDOM_RANGE_START || randomValue > RANDOM_RANGE_END) {
            throw new IllegalArgumentException(INVALID_RANDOM_RANGE.getMessage());
        }
    }

    public List<Car> determineWinners() {
        final Car maxMileageCar = racingCars.findMaxMileageCar();
        return racingCars.findSameMileageCar(maxMileageCar);
    }

    public String play() {
        StringBuilder roundResult = new StringBuilder();
        for (int i = 0; i < tryCount; i++) {
            decideRacingCarsMoveOrNot();
            racingCars.getRacingCars().forEach(car -> roundResult.append(car).append(NEW_LINE));
            roundResult.append(NEW_LINE);
        }
        return roundResult.toString();
    }

}
