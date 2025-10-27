package racingcar;

import java.util.ArrayList;
import java.util.List;

public class WinnerFinder {

    public static List<String> findWinners(List<Car> cars) {
        int maxPosition = findMaxPosition(cars);
        return findCarsWithPosition(cars, maxPosition);
    }

    private static int findMaxPosition(List<Car> cars) {
        int maxPosition = 0;
        for (Car car : cars) {
            if (car.getPosition() > maxPosition) {
                maxPosition = car.getPosition();
            }
        }
        return maxPosition;
    }

    private static List<String> findCarsWithPosition(List<Car> cars, int targetPosition) {
        List<String> winners = new ArrayList<>();
        for (Car car : cars) {
            if (car.getPosition() == targetPosition) {
                winners.add(car.getName());
            }
        }
        return winners;
    }
}

