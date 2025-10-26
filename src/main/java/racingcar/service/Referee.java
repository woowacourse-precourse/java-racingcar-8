package racingcar.service;

import java.util.ArrayList;
import java.util.List;
import racingcar.domain.entity.Car;
import racingcar.domain.entity.Cars;

public class Referee {

    public List<String> findWinners(Cars cars) {
        int maxPosition = maxPosition(cars);
        List<String> winners = new ArrayList<>();
        for (Car car : cars.getValues()) {
            if (maxPosition == car.getPosition().getValue()) {
                winners.add(car.getName().getValue());
            }
        }
        return winners;
    }

    private int maxPosition(Cars cars) {
        int max = 0;
        for (Car car : cars.getValues()) {
            int carPosition = car.getPosition().getValue();
            if (max < carPosition) {
                max = carPosition;
            }
        }
        return max;
    }
}
