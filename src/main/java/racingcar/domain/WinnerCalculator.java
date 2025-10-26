package racingcar.domain;

import java.util.ArrayList;
import java.util.List;

public class WinnerCalculator {
    
    public List<String> findWinners(List<Car> cars) {
        int maxPosition = findMaxPosition(cars);
        return findCarsAtPosition(cars, maxPosition);
    }

    private int findMaxPosition(List<Car> cars) {
        int maxPosition = 0;
        for (Car car : cars) {
            if (car.getPosition() > maxPosition) {
                maxPosition = car.getPosition();
            }
        }
        return maxPosition;
    }

    private List<String> findCarsAtPosition(List<Car> cars, int position) {
        List<String> winners = new ArrayList<>();
        for (Car car : cars) {
            if (car.getPosition() == position) {
                winners.add(car.getName());
            }
        }
        return winners;
    }
}

