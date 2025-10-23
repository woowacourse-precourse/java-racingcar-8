package racingcar;

import java.util.ArrayList;
import java.util.List;

public class RacingResult {

    public List<String> findWinners(List<Car> cars) {
        int maxPosition = findMaxPosition(cars);
        return getWinnerNames(cars, maxPosition);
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

    private List<String> getWinnerNames(List<Car> cars, int maxPosition) {
        List<String> winners = new ArrayList<>();
        for (Car car : cars) {
            if (car.getPosition() == maxPosition) {
                winners.add(car.getName());
            }
        }
        return winners;
    }
}
