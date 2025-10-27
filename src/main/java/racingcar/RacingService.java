package racingcar;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;

public class RacingService {
    private final List<Car> cars;

    public RacingService(List<Car> cars) {
        this.cars = cars;
    }

    public void play(int tryCount) {
        for (int count = 0; count < tryCount; count++) {
            moveCars();
        }
    }

    public void moveCars() {
        cars.forEach(car -> {
            if (canMove()) {
                car.move();
            }
        });
    }

    public boolean canMove() {
        return Randoms.pickNumberInRange(0, 9) >= 4;
    }

    public List<String> findWinners() {
        int maxPos = getMaxPos();
        return cars.stream().filter(car -> car.pos == maxPos).map(car -> car.name).toList();
    }
    private int getMaxPos() {
        return cars.stream().mapToInt(car -> car.pos).max().orElse(0);
    }
}

