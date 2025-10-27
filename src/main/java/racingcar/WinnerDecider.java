package racingcar;

import java.util.ArrayList;
import java.util.List;

public class WinnerDecider {
    public List<String> findWinners(List<Car> cars) {
        int furthestPosition = 0;
        for (Car car : cars) {
            if (car.isFurtherThan(furthestPosition)) {
                furthestPosition = car.getPosition();
            }
        }

        List<String> winners = new ArrayList<>();
        for (Car car : cars) {
            if (car.isAtPosition(furthestPosition)) {
                winners.add(car.getName());
            }
        }

        return winners;
    }
}
