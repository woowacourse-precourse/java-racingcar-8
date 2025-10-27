package racingcar;

import java.util.List;
import camp.nextstep.edu.missionutils.Randoms;

public class RacingService {
    private final List<Car> cars;

    private final int START_RANGE_INCLUSIVE = 0;
    private final int END_RANGE_INCLUSIVE = 9;

    public RacingService(List<Car> cars) {
        this.cars = cars;
    }

    public void runRound() {
        for (Car car : cars) {
            int randomNumber = Randoms.pickNumberInRange(START_RANGE_INCLUSIVE, END_RANGE_INCLUSIVE);
            car.tryMove(randomNumber);
        }
    }
}
