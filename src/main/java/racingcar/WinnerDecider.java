package racingcar;

import java.util.ArrayList;
import java.util.List;

public class WinnerDecider {
    public List<String> decideWinners(List<Car> cars) {
        int furthestPosition = 0;
        for (Car car : cars) {
            if (car.getPosition() > furthestPosition) {
                furthestPosition = car.getPosition();
            }
        }

        List<String> winners = new ArrayList<>();
        for (Car car : cars) {
            if (car.getPosition() == furthestPosition) {
                winners.add(car.getName());
            }
        }

        return winners;
    }
}
