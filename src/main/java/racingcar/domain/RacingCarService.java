package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.Arrays;
import java.util.List;

public class RacingCarService {

    public RacingResult startRace(Car[] cars, int tryCount) {
        RacingResult racingResult = new RacingResult();

        for (int i = 0; i < tryCount; i++) {
            runSingleRound(cars);
            racingResult.addRoundResult(RacingRoundResult.from(cars));
        }

        for (String winner : findWinners(cars)) {
            racingResult.addWinner(winner);
        }

        return racingResult;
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

    private List<String> findWinners(Car[] cars) {
        int highestPosition = Arrays.stream(cars)
                .mapToInt(Car::getCurrentPosition)
                .max()
                .orElse(0);

        return Arrays.stream(cars)
                .filter(car -> car.getCurrentPosition() == highestPosition)
                .map(Car::getName)
                .toList();
    }
}
