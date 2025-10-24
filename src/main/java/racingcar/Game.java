package racingcar;

import static camp.nextstep.edu.missionutils.Randoms.pickNumberInRange;

import java.util.List;

public class Game {

    public int pickRandomNumber() {
        return pickNumberInRange(0, 9);
    }

    public List<Car> playGame(int count, List<Car> cars) {
        while (count > 0) {
            cars.stream()
                    .filter(car -> pickRandomNumber() >= 4)
                    .forEach(Car::move);
            count--;
        }
        return cars;
    }

}
