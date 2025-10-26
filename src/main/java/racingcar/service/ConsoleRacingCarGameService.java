package racingcar.service;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.domain.Car;
import racingcar.domain.Cars;

public class ConsoleRacingCarGameService implements RacingCarGameService {

    private static final int RANDOM_MIN = 0;
    private static final int RANDOM_MAX = 9;

    @Override
    public void moveCars(Cars cars) {
        for (Car car : cars.getCars()) {
            int randomNumber = Randoms.pickNumberInRange(RANDOM_MIN, RANDOM_MAX);
            car.move(randomNumber);
        }
    }

    @Override
    public int getMaxStep(Cars cars) {
        return cars.getCars().stream()
                .mapToInt(Car::getStep)
                .max()
                .orElse(0);
    }
}