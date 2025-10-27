package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.Arrays;
import java.util.List;
import racingcar.presentaion.OutputView;

public class RacingCarService {

    private final OutputView outputView;

    public RacingCarService(OutputView outputView) {
        this.outputView = outputView;
    }

    public void startRace(Car[] cars, int tryCount) {
        for (int i = 0; i < tryCount; i++) {
            runSingleRound(cars);
            outputView.printRoundResult(cars);
        }
        outputView.printWinners(findWinners(cars));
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
